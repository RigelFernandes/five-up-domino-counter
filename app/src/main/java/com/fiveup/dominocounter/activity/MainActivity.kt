package com.fiveup.dominocounter.activity

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.media.midi.MidiManager
import android.os.Bundle
import android.support.design.widget.NavigationView
import android.support.design.widget.Snackbar
import android.support.design.widget.TabLayout
import android.support.v4.app.Fragment
import android.support.v4.app.FragmentManager
import android.support.v4.app.FragmentPagerAdapter
import android.support.v4.view.GravityCompat
import android.support.v4.widget.DrawerLayout
import android.support.v7.app.ActionBarDrawerToggle
import android.support.v7.app.AppCompatActivity
import android.support.v7.graphics.drawable.DrawerArrowDrawable
import android.util.Log
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Button
import android.widget.SlidingDrawer
import android.widget.TextView
import android.widget.Toast
import com.fiveup.dominocounter.R
import com.fiveup.dominocounter.R.string.navigation_drawer_open
import com.fiveup.dominocounter.config.ConfiguracaoFirebase
import com.fiveup.dominocounter.help.Base64Custom
import com.fiveup.dominocounter.help.Preferencias
import com.fiveup.dominocounter.model.Campeonato
import com.fiveup.dominocounter.model.Usuario
import com.github.amlcurran.showcaseview.ShowcaseView
import com.github.amlcurran.showcaseview.targets.ActionViewTarget
import com.github.amlcurran.showcaseview.targets.PointTarget
import com.github.amlcurran.showcaseview.targets.ViewTarget
import com.github.florent37.tutoshowcase.TutoShowcase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import com.squareup.picasso.Picasso
import kotlinx.android.synthetic.main.activity_main.*
import kotlinx.android.synthetic.main.app_bar_main.*
import kotlinx.android.synthetic.main.nav_header_main.*
import kotlinx.android.synthetic.main.nav_header_main.view.*
import me.toptas.fancyshowcase.FancyShowCaseView

class MainActivity : AppCompatActivity(), NavigationView.OnNavigationItemSelectedListener {

    private var usuarioAutenticacao: FirebaseAuth? = null
    private var uid: String? = null
    private var owner: String? = null
    private var usuario: Usuario? = null
    private var groupid = 0
    private var itemid = 0
    private var championshipSubmenu: Menu? = null
    val PREFS_FILENAME = "com.fiveup.dominocounter.prefs"
    var prefs: SharedPreferences? = null
    var showcase: ShowcaseView.Builder? = null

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

        prefs = this.getSharedPreferences(PREFS_FILENAME, Context.MODE_PRIVATE)

        val tutorialStatus = prefs!!.getBoolean("tutorialStatus",false)

        val nameChampionship = prefs!!.getString("nameChampionship","DEFAULT")

        if (nameChampionship != "DEFAULT") {
            val mActionBarToolbar = findViewById<android.support.v7.widget.Toolbar>(R.id.toolbar)
            setSupportActionBar(mActionBarToolbar)
            supportActionBar?.setTitle("Five-up - $nameChampionship")
            //setTitle("Five-up - $nameChampionship")
        } else {
            /*FancyShowCaseView.Builder(this)
                    .focusOn(fab)
                    .title("Title :D")
                    .build()
                    .show()*/

            /*TutoShowcase.from(this)
                    //.setContentView(R.layout.tutorial_choose_create_championship)
                    .on(fab)
                    .addCircle()
                    .withBorder()
                    .onClick(View.OnClickListener {
                        Log.d(TAG,"entrou showcaseview")
                    })
                    .show()*/

            /*TutoShowcase.from(this)
                    .on(nav_view)
                    //.displaySwipableLeft()
                    .addCircle()
                    .withBorder()
                    .show()*/

            val closeButton = Button(this)
            closeButton.setBackgroundColor(200)
            closeButton.setEnabled(false)

            showcase = ShowcaseView.Builder(this)
                    //.setTarget (ActionViewTarget(this, ActionViewTarget.Type.HOME))
                    //.setTarget(ActionViewTarget(this, ActionViewTarget.Type.SPINNER))
                    //.setTarget(ViewTarget(fab)) //esse funciona no fab
                    //.setTarget(ViewTarget(R.id.fab, this)) //esse tb funciona no fab
                    .setTarget(PointTarget(0,0  ))
                    //.setTarget(ViewTarget(R.id.action_bar, this))
                    .setContentTitle("No championship selected")
                    .setContentText("Click in is button to open the menu where you " +
                            "can select the championship you want or you can create " +
                            "a brand new championship and invite your friends! :D")
                    .blockAllTouches()
                    .hideOnTouchOutside()
                    /*.setOnClickListener {
                        val intent = Intent(this@MainActivity, ChamaPartida::class.java)
                        startActivity(intent)
                    }*/
                    //.replaceEndButton(closeButton)

            showcase?.build()

            //TODO inserir ShowcaseView para facilitar entendimento do codigo
        }

        if (tutorialStatus == false) {
            val intent = Intent(this@MainActivity, TutorialFragment::class.java)
            startActivity(intent)
        }

        usuarioAutenticacao = ConfiguracaoFirebase.getFirebaseAutenticacao()

        var user = usuarioAutenticacao!!.currentUser
        Log.d(TAG, user?.displayName)
        Log.d(TAG, user?.email)

        val preferencias = Preferencias(this@MainActivity)
        uid = Base64Custom.codificarBase64(user?.email)
        preferencias.salvarDados(uid)

        usuario = Usuario()
        usuario?.setId(uid)
        usuario?.setNome(user?.displayName)
        usuario?.setEmail(user?.email)
        usuario?.salvar()

        Log.d(TAG, usuario?.id)
        Log.d(TAG, usuario?.email)
        Log.d(TAG, usuario?.nome)

        setSupportActionBar(toolbar)
        // Create the adapter that will return a fragment for each of the three
        // primary sections of the activity.
        mSectionsPagerAdapter = SectionsPagerAdapter(supportFragmentManager)

        // Set up the ViewPager with the sections adapter.
        container.adapter = mSectionsPagerAdapter

        container.addOnPageChangeListener(TabLayout.TabLayoutOnPageChangeListener(tabs))
        tabs.addOnTabSelectedListener(TabLayout.ViewPagerOnTabSelectedListener(container))

        fab.setOnClickListener { _ ->
            val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")
            if (keyChampionship == "DEFAULT") {
                Snackbar.make(fab,"Choose a championship or create one to start a match", Snackbar.LENGTH_LONG)
                        .setAction("Action",null).show()
            } else {
                val intent = Intent(this@MainActivity, ChamaPartida::class.java)
                startActivity(intent)
            }
        }

        val toggle = ActionBarDrawerToggle(
                this,
                drawer_layout,
                toolbar, navigation_drawer_open,
                R.string.navigation_drawer_close)
        drawer_layout.addDrawerListener(toggle)
        toggle.syncState()
        drawer_layout.addDrawerListener(object : DrawerLayout.DrawerListener {

            override fun onDrawerOpened(drawerView: View) {
                Log.d(TAG,"Drawer is open! We can")
                /*showcase?.setContentTitle("Click here to create a new championship!")
                showcase?.setContentText("You are doing well :D")
                showcase?.setTarget(PointTarget(200,600))*/

                if (nameChampionship == "DEFAULT") {
                    val showcase2 = ShowcaseView.Builder(this@MainActivity)
                            .setTarget(PointTarget(0,0  ))
                            .setContentTitle("Create a new championship or choose one")
                            .setContentText("If you want to be part of an existing " +
                                    "championship ask a friend to invite you!")
                            .setTarget(PointTarget(200,700))
                            .hideOnTouchOutside()
                            .blockAllTouches()
                    showcase2.build()
                }


            }
            override fun onDrawerClosed(drawerView: View) {

            }
            override fun onDrawerSlide(drawerView: View, slideOffset: Float) {

            }
            override fun onDrawerStateChanged(newState: Int) {

            }
        })

        // set header items
        nav_view.setNavigationItemSelectedListener(this)
        val header = nav_view.getHeaderView(0)
        val tvHeaderName = header.findViewById<TextView>(R.id.tv_header_name_main)
        val tvHeaderEmail = header.findViewById<TextView>(R.id.tv_header_email_main)
        val targetImageView = header.img_header_profile_image

        targetImageView.setOnClickListener { _ ->
            val intent = Intent(this@MainActivity, PreferenceActivity::class.java)
            startActivity(intent)
        }

        Log.d(TAG,"nome: "+usuario?.nome+" email: "+usuario?.email+" url: "+usuario?.avatar)
        tvHeaderName.text = usuario?.nome
        tvHeaderEmail.text = usuario?.email

        //set section 1 items
        val navView = findViewById<NavigationView>(R.id.nav_view)
        val m = navView.menu
        m.add(0,0,0,"New Championship").setIcon(R.drawable.ic_add_championship2)
        //m.add(0,1,0,"Invite Players").setIcon(R.drawable.ic_menu_send)

        val championshipSubmenu = m.addSubMenu(1,0,0,"Choose the championship")
        //championshipSubmenu.setGroupCheckable(0, true, true);

        val ref = FirebaseDatabase.getInstance().getReference("/usuarios")
        ref.child("/$uid").addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(p0: DataSnapshot) {
                val user = p0.getValue(Usuario::class.java)
                Picasso.get().load(user?.avatar).into(targetImageView)
                Log.d(TAG,"url: "+usuario?.avatar)
            }

            override fun onCancelled(p0: DatabaseError?) {
            }
        })

        ref.child("/$uid").child("championship").addListenerForSingleValueEvent(object: ValueEventListener {
            override fun onDataChange(p0: DataSnapshot) {
                //val championship = p0.getValue(Usuario::class.java)
                val champChildren = p0.children
                //val teste = p0.key //get key of a given value
                //val conte = p0.childrenCount //get number of children of a given query

                champChildren.forEach {

                    val reff = FirebaseDatabase.getInstance().getReference()
                    reff.child("championship").child(it.key).child("config").addListenerForSingleValueEvent(object: ValueEventListener {
                        override fun onDataChange(p0: DataSnapshot?) {
                            val snap = p0?.getValue(Campeonato::class.java)
                            // adicionar campeonatos
                            championshipSubmenu.add(1,itemid,0,snap?.nome)

                            val editor = prefs!!.edit()
                            editor.putString(itemid.toString(), it.key)
                            editor.apply()

                            Log.d(TAG,"nome: "+snap?.nome+" gID: "+groupid+" iID: "+itemid)
                            groupid = groupid + 1
                            itemid = itemid + 1
                        }
                        override fun onCancelled(p0: DatabaseError?) {
                        }
                    })
                    Log.d(TAG,"key: "+it.key)
                }
                Log.d(TAG,"url: "+usuario?.avatar)
            }

            override fun onCancelled(p0: DatabaseError?) {
            }
        })

        Picasso.get().load(usuario?.avatar).into(targetImageView)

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
        Log.d(TAG,"Drawer opened!")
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
            R.id.item_invite -> {
                val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")
                if (keyChampionship == "DEFAULT") {
                    Snackbar.make(fab,"Choose a championship or create one to invite players", Snackbar.LENGTH_LONG)
                            .setAction("Action",null).show()
                } else {
                    val intent = Intent(this@MainActivity, InviteActivity::class.java)
                    startActivity(intent)
                }
                return true
            }
            R.id.item_configuracoes -> {
                val keyChampionship = prefs!!.getString("keyChampionship","DEFAULT")
                if (keyChampionship == "DEFAULT") {
                    Snackbar.make(fab,"Choose a championship or create one to view championship settings", Snackbar.LENGTH_LONG)
                            .setAction("Action",null).show()
                } else {
                    val ref = FirebaseDatabase.getInstance().getReference("championship/$keyChampionship/config")
                    ref.addListenerForSingleValueEvent(object : ValueEventListener {
                        override fun onDataChange(p0: DataSnapshot?) {
                            val snapsho = p0!!.getValue(Campeonato::class.java)
                            val nome = snapsho?.nome
                            val owner = snapsho?.owner
                            //Toast.makeText(this@MainActivity,"$owner",Toast.LENGTH_LONG).show()

                            if (uid == owner) {
                                val intent = Intent(this@MainActivity, EditChampionshipActivity::class.java)
                                startActivity(intent)
                                Log.d(TAG, "uid $uid owner $owner")
                            } else {
                                val intent = Intent(this@MainActivity, ViewChampionshipActivity::class.java)
                                startActivity(intent)
                                Log.d(TAG, "commom user $uid owner $owner")
                            }
                        }

                        override fun onCancelled(p0: DatabaseError?) {

                        }
                    })
                }
                return true
            }
            R.id.item_help -> {
                val editor = prefs!!.edit()
                editor.putBoolean("tutorialStatus", false)
                editor.apply()
                val intent = Intent(this@MainActivity, TutorialFragment::class.java)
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
        if (item.groupId == 0) {
            if (item.itemId == 0) {
                val intent = Intent(this@MainActivity, NewChampionshipActivity::class.java)
                startActivity(intent)
                Log.d(TAG,"gID: "+item.groupId+" itemID: "+item.itemId.toString()+" order: "+item.order.toString()+" primeiro if")
            } else if (item.itemId == 1) {
                //TODO opcao para convidar jogadores para o campeonato atual
                Log.d(TAG,"gID: "+item.groupId+" itemID: "+item.itemId.toString()+" order: "+item.order.toString()+" primeiro if")
            }
        } else if (item.groupId == 1) {
            // resgata key do campeonato do item pressionado
            val keyChampionship = prefs!!.getString(item.itemId.toString(),"DEFAULT")
            // salva a key do campeonato resgatado do item menu pressionado e salva em "keyChampionship"
            val editor = prefs!!.edit()
            editor.putString("keyChampionship", keyChampionship)
            editor.commit()

            val ref = FirebaseDatabase.getInstance().getReference("championship/$keyChampionship/config")
            ref.addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(p0: DataSnapshot?) {
                    val nameChampionship = p0!!.child("nome").getValue(String::class.java)
                    val owner = p0.child("owner").getValue(String::class.java)
                    Toast.makeText(this@MainActivity,"Championship $nameChampionship selected!",Toast.LENGTH_LONG).show()
                    editor.putString("nameChampionship", nameChampionship)
                    editor.putString("owner", owner)
                    editor.commit()
                    /*Snackbar.make(nav_view, "Championship $nameChampionship selected!", Snackbar.LENGTH_LONG)
                            .setAction("Action", null).show()*/

                    finish()

                    val intent = Intent(this@MainActivity, MainActivity::class.java)
                    startActivity(intent)
                }

                override fun onCancelled(p0: DatabaseError?) {

                }
            })


            Log.d(TAG,"key: "+keyChampionship+" gID: "+item.groupId+" itemID: "+item.itemId.toString()+" order: "+item.order.toString()+" segundo if")
            Log.d(TAG,"key salva em prefs/keyChampioniship: "+prefs!!.getString("keyChampionship","DEFAULT"))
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