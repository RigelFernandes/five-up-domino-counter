package com.fiveup.dominocounter.activity

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.support.v7.app.AppCompatActivity
import android.os.Bundle
import android.provider.MediaStore
import android.util.Log
import android.view.View
import android.widget.ProgressBar
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.help.Base64Custom
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.storage.FirebaseStorage
import kotlinx.android.synthetic.main.activity_profile.*

class PreferenceActivity : AppCompatActivity() {

    private var progressBar:ProgressBar? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        fetchCurrentUser() //recuperar avatar atual...

        fabe.setOnClickListener { _ ->
            //Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG).setAction("Action", null).show()
            uploadImageFirebase()
        }

        btn_select_photo.setOnClickListener {

            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent,0)

            Log.d("PreferencesActivity", "botao funcionando")
        }

        progressBar = findViewById<View>(R.id.progressBar2) as ProgressBar?
        progressBar?.setVisibility(View.GONE)

    }

    private fun fetchCurrentUser() {
        //val uid = FirebaseAuth.getInstance().uid


    }

    var selectedPhotoUri: Uri? = null

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 0 && resultCode == Activity.RESULT_OK && data != null) {
            Log.d("PreferencesActivity", "resgatou")

            selectedPhotoUri = data.data

            val bitmap = MediaStore.Images.Media.getBitmap(contentResolver,selectedPhotoUri)

            btn_imgview_select_photo_upload.setImageBitmap(bitmap)

            btn_select_photo.alpha = 0f

            //val bitmapDrawable = BitmapDrawable(bitmap)
            //bt_select_photo.setBackgroundDrawable(bitmapDrawable)
        }
    }

    private fun uploadImageFirebase() {
        if (selectedPhotoUri == null) return

        val user = FirebaseAuth.getInstance().currentUser!!.email
        val filename = Base64Custom.codificarBase64(user)
        Log.d("PreferenceActivity", "The current user is: $filename")
        progressBar?.setVisibility(View.VISIBLE)

        val ref = FirebaseStorage.getInstance().getReference("/users/avatar/$filename")
        ref.putFile(selectedPhotoUri!!)
                .addOnSuccessListener {
                    Log.d("PreferencesActivity","uploaded image sucessfully! ${it.metadata?.path}")
                    ref.downloadUrl.addOnSuccessListener {
                        it.toString()
                        Log.d("PreferenceActivity","File Location: $it")
                        saveUserReferenceAvatar(it.toString())
                        progressBar?.setVisibility(View.GONE)
                        Toast.makeText(this,"Image updated!",Toast.LENGTH_SHORT).show()
                        val intent = Intent(this,MainActivity::class.java)
                        startActivity(intent)
                    }
                }
    }

    private fun saveUserReferenceAvatar(profileImageUrl: String) {
        val user = FirebaseAuth.getInstance().currentUser?.email
        val uid = Base64Custom.codificarBase64(user)
        val ref = FirebaseDatabase.getInstance().getReference("/usuarios/$uid/avatar/")

        ref.setValue(profileImageUrl)
                .addOnSuccessListener {
                    Log.d("PreferenceActivity","Url salva no node $uid value: $profileImageUrl")
                }
                .addOnFailureListener {
                    Log.d("PreferenceActivity","Falha ao salvar $uid value: $profileImageUrl. Motivo $it")
                }
    }
}