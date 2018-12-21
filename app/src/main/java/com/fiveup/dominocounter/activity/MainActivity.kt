package com.fiveup.dominocounter.activity


import android.content.Intent
import android.os.Bundle
import android.support.design.widget.TabLayout
import android.support.v4.app.Fragment
import android.support.v4.app.FragmentManager
import android.support.v4.app.FragmentPagerAdapter
import android.support.v7.app.AppCompatActivity
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.help.Base64Custom
import com.fiveup.dominocounter.help.Preferencias
import com.fiveup.dominocounter.model.Usuario
import com.google.firebase.auth.FirebaseAuth
import kotlinx.android.synthetic.main.activity_main.*


class MainActivity : AppCompatActivity() {
    private var usuarioAutenticacao: FirebaseAuth? = null
    private var identificadorUsuarioLogado: String? = null
    private var usuario: Usuario? = null
    //companion object {
        val EXTRA_MESSAGE = "com.fiveup.dominocounter.MESSAGE"
        val EXTRA_JOG1 = "com.fiveup.dominocounter.MESSAGE"
        val EXTRA_JOG2 = "com.fiveup.dominocounter.MESSAGE"
        val EXTRA_JOG3 = "com.fiveup.dominocounter.MESSAGE"
        val EXTRA_JOG4 = "com.fiveup.dominocounter.MESSAGE"
    //}

    /*                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               **
     * The [android.support.v4.view.PagerAdapter] that will provide
     * fragments for each of the sections. We use a
     * {@link FragmentPagerAdapter} derivative, which will keep every
     * loaded fragment in memory. If this becomes too memory intensive, it
     * may be best to switch to a
     * [android.support.v4.app.FragmentStatePagerAdapter].
     */
    private var mSectionsPagerAdapter: SectionsPagerAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        usuarioAutenticacao = ConfiguracaoFirebase.getFirebaseAutenticacao()

        var user = usuarioAutenticacao!!.currentUser;
        Log.d("teste", user?.displayName);
        Log.d("teste", user?.email);

        val preferencias = Preferencias(this@MainActivity)
        identificadorUsuarioLogado = Base64Custom.codificarBase64(user?.email)
        preferencias.salvarDados(identificadorUsuarioLogado);

        usuario = Usuario()

        usuario?.setId(identificadorUsuarioLogado)
        usuario?.setNome(user?.displayName)
        usuario?.setEmail(user?.email)
        usuario?.salvar()

        Log.d("usuariomain", usuario?.id)
        Log.d("usuariomain", usuario?.email)
        Log.d("usuariomain", usuario?.nome)

        setSupportActionBar(toolbar)
        // Create the adapter that will return a fragment for each of the three
        // primary sections of the activity.
        mSectionsPagerAdapter = SectionsPagerAdapter(supportFragmentManager)

        // Set up the ViewPager with the sections adapter.
        container.adapter = mSectionsPagerAdapter

        container.addOnPageChangeListener(TabLayout.TabLayoutOnPageChangeListener(tabs))
        tabs.addOnTabSelectedListener(TabLayout.ViewPagerOnTabSelectedListener(container))

        fab.setOnClickListener { view ->
            /*val database = FirebaseDatabase.getInstance()
            val myRef = database.getReference("partidas")
            val key = database.getReference("jobs").push().key

            data class Partida(
                    val jogador1: Boolean,
                    val jogador2: Boolean,
                    val jogador3: Boolean,
                    val jogador4: Boolean,
                    val placar1: Int,
                    val placar2: Int,
                    val status: String = "Andamento",
                    val tsinicial: Long = -1*System.currentTimeMillis(),
                    val tsfinal: Long = 0)*/

            //val partidas = HashMap<String, Partida>()
            //partidas.put("$key", Partida(true, true,false,false,0,0))
            //myRef.setValue(partidas)

            //myRef.child("$key").setValue(Partida(true,true,false,false,0,0))

            //Toast.makeText(this, "asdf", Toast.LENGTH_SHORT).show()
            val intent = Intent(this@MainActivity, ChamaPartida::class.java)
            //val message = "$key"
            //intent.putExtra(EXTRA_MESSAGE, message)
            startActivity(intent)
        }

    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.menu_main, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        when (item.itemId) {
            R.id.item_sair -> {
                deslogarUsuario()
                return true
            }
            R.id.item_configuracoes -> {
                val intent = Intent(this@MainActivity, Main2Activity::class.java)
                startActivity(intent)
                return true
            }
            R.id.item_preferencias -> {
                val intent = Intent(this@MainActivity, PreferenceActivity::class.java)
                startActivity(intent)
                return true
            }


            else -> return super.onOptionsItemSelected(item)
        }
    }

    fun deslogarUsuario() {
        usuarioAutenticacao!!.signOut()
        val intent = Intent(this@MainActivity, LoginActivity::class.java)
        startActivity(intent)
        finish()
    }

    /**
     * A [FragmentPagerAdapter] that returns a fragment corresponding to
     * one of the sections/tabs/pages.
     */
    inner class SectionsPagerAdapter(fm: FragmentManager) : FragmentPagerAdapter(fm) {

        override fun getItem(position: Int): Fragment {
            if (position == 0) {
                return MyMatchesFragment()
            }
            if (position == 1) {
                return AllMatchesFragment()
            }
            if (position == 2) {
                return Tab3Ranking()
            } else {
                return Tab4Hall()
            }
        }

        override fun getCount(): Int {
            // Show 3 total pages.
            return 4
        }
    }
}