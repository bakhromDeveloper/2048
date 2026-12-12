package uz.bakhrom.game2048

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import uz.bakhrom.game2048.settings.Settings

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        findViewById<View>(R.id.play_game).setOnClickListener {
            startActivity(Intent(this, PlayActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        findViewById<TextView>(R.id.txt_best).text = Settings.getInstance().getRecord().toString()
    }
}
