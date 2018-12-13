package com.fiveup.dominocounter.activity

import android.app.Activity
import android.content.Intent
import android.graphics.drawable.BitmapDrawable
import android.net.Uri
import android.os.Bundle
import android.provider.MediaStore
import android.support.design.widget.Snackbar
import android.support.v7.app.AppCompatActivity
import android.util.Log
import com.fiveup.dominocounter.R
import com.google.firebase.storage.FirebaseStorage

import kotlinx.android.synthetic.main.activity_preferences.*
import kotlinx.android.synthetic.main.content_preferences.*

class PreferencesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_preferences)
        //setSupportActionBar(toolbar)

        fab.setOnClickListener { view ->
            //Snackbar.make(view, "Replace with your own action", Snackbar.LENGTH_LONG).setAction("Action", null).show()
            uploadImageFirebase()
        }

        bt_select_photo.setOnClickListener {

            val intent = Intent(Intent.ACTION_PICK)
            intent.type = "image/*"
            startActivityForResult(intent,0)

            Log.d("PreferencesActivity", "botao funcionando")
        }
    }

    var selectedPhotoUri: Uri? = null

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (requestCode == 0 && resultCode == Activity.RESULT_OK && data != null) {
            Log.d("PreferencesActivityREs", "resgatou")

            selectedPhotoUri = data.data

            val bitmap = MediaStore.Images.Media.getBitmap(contentResolver,selectedPhotoUri)

            //imgview_select_photo.setIma

            bt_select_photo.alpha = 0f

            //val bitmapDrawable = BitmapDrawable(bitmap)
            //bt_select_photo.setBackgroundDrawable(bitmapDrawable)
        }
    }

    private fun uploadImageFirebase() {
        if (selectedPhotoUri == null) return

        val filename = "cmlnZWxmZXJuYW5kZXNAZ21haWwuY29t" //TODO use key from shared preferences
        val ref = FirebaseStorage.getInstance().getReference("/users/avatar/$filename")
        ref.putFile(selectedPhotoUri!!)
                .addOnSuccessListener {
                    Log.d("PreferencesActivity","uploaded image sucessfully! ${it.metadata?.path}")
                }
    }

}
