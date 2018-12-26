package com.fiveup.dominocounter.activity

import android.content.Intent
import android.os.Bundle
import android.provider.ContactsContract
import android.support.design.widget.NavigationView
import android.support.design.widget.TabLayout
import android.support.v4.app.Fragment
import android.support.v4.app.FragmentManager
import android.support.v4.app.FragmentPagerAdapter
import android.support.v4.view.GravityCompat
import android.support.v7.app.ActionBarDrawerToggle
import android.support.v7.app.AppCompatActivity
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.widget.TextView
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.help.Base64Custom
import com.fiveup.dominocounter.help.Preferencias
import com.fiveup.dominocounter.model.Campeonato
import com.fiveup.dominocounter.model.Usuario
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.squareup.picasso.Picasso
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.app_bar_main.*
import kotlinx.android.synthetic.main.nav_header_main.view.*

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private var usuarioAutenticacao: FirebaseAuth? = null
    private var identificadorUsuarioLogado: String? = null
    private var usuario: Usuario? = null
    val EXTRA_MESSAGE = "com.fiveup.dominocounter.MESSAGE"
    private val TAG = "MainActivity"
    /*                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               **
 * The [android.support.v4.view.PagerAdapter] that will provide
 * fragments for each of the sections. We use a
 * {@link FragmentPagerAdapter} derivative, which will keep every
 * loaded fragment in memory. If this becomes too memory intensive, it
 * may be best to switch to a
 * [android.support.v4.app.FragmentStatePagerAdapter].
 */
    private var mSectionsPagerAdapter: MainActivity.SectionsPagerAdapter? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        usuarioAutenticacao = ConfiguracaoFirebase.getFirebaseAutenticacao()

        var user = usuarioAutenticacao!!.currentUser
        Log.d("teste", user?.displayName)
        Log.d("teste", user?.email)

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

        //TODO retrieve the elements of header and after that set text of the textview
        // View header = navigationView.getHeaderView(0)
        //TextView text = (TextView) header.findViewById(R.id.textView);

        setSupportActionBar(toolbar)
        // Create the adapter that will return a fragment for each of the three
        // primary sections of the activity.
        mSectionsPagerAdapter = SectionsPagerAdapter(supportFragmentManager)

        // Set up the ViewPager with the sections adapter.
        container.adapter = mSectionsPagerAdapter

        container.addOnPageChangeListener(TabLayout.TabLayoutOnPageChangeListener(tabs))
        tabs.addOnTabSelectedListener(TabLayout.ViewPagerOnTabSelectedListener(container))

        fab.setOnClickListener { _ ->
            val intent = Intent(this@MainActivity, ChamaPartida::class.java)
            startActivity(intent)
        }

        val toggle = ActionBarDrawerToggle(
                this, drawer_layout, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close)
        drawer_layout.addDrawerListener(toggle)
        toggle.syncState()

        // set header items
        nav_view.setNavigationItemSelectedListener(this)
        //val nav_Header_View = nav_view.inflateHeaderView(R.layout.nav_header_main)
        val header = nav_view.getHeaderView(0)
        val tvHeaderName = header.findViewById<TextView>(R.id.tv_header_name_main)
        val tvHeaderEmail = header.findViewById<TextView>(R.id.tv_header_email_main)
        val targetImageView = header.img_header_profile_image
        Log.d(TAG,"nome: "+usuario?.nome+" email: "+usuario?.email+" url: "+usuario?.avatar)
        tvHeaderName.text = usuario?.nome
        tvHeaderEmail.text = usuario?.email

        //set section 1 items
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val m = navView.menu
        val championshipMenu = m.addSubMenu(0,0,0,"Championship Manager")

        val ref = FirebaseDatabase.getInstance().getReference("/usuarios")
        ref.child("/$identificadorUsuarioLogado").addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(p0: DataSnapshot) {
                val user = p0.getValue(Usuario::class.java)
                Picasso.get().load(user?.avatar).into(targetImageView)
                Log.d(TAG,"url: "+usuario?.avatar)
            }

            override fun onCancelled(p0: DatabaseError?) {
            }
        })

        ref.child("/$identificadorUsuarioLogado").child("championship").addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(p0: DataSnapshot) {
                val championship = p0.getValue(Usuario::class.java)
                val champChildren = p0.children
                val teste = p0.key
                val conte = p0.childrenCount

                champChildren.forEach {

                    val ref = FirebaseDatabase.getInstance().getReference()
                    ref.child(it.key).child("config").addListenerForSingleValueEvent(object: ValueEventListener {
                        override fun onDataChange(p0: DataSnapshot?) {
                            val snap = p0?.getValue(Campeonato::class.java)
                            championshipMenu.add(snap?.nome)
                        }
                        override fun onCancelled(p0: DatabaseError?) {
                        }
                    })
                    Log.d(TAG,"key "+it.key)
                }

                Log.d(TAG,"url: "+usuario?.avatar)
            }

            override fun onCancelled(p0: DatabaseError?) {
            }
        })

        Picasso.get().load(usuario?.avatar).into(targetImageView)

        //img_header_profile_image?.setImageBitmap(usuario?.avatar)
    }


    override fun onBackPressed() {
        if (drawer_layout.isDrawerOpen(GravityCompat.START)) {
            drawer_layout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        // Inflate the menu; this adds items to the action bar if it is present.
        menuInflater.inflate(R.menu.main, menu)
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

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        // Handle navigation view item clicks here.
        when (item.itemId) {
            R.id.nav_camera -> {
                // Handle the camera action
            }
            R.id.nav_gallery -> {

            }
            R.id.nav_slideshow -> {

            }
            R.id.nav_manage -> {

            }
            R.id.nav_share -> {

            }
            R.id.nav_send -> {

            }
        }

        drawer_layout.closeDrawer(GravityCompat.START)
        return true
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
