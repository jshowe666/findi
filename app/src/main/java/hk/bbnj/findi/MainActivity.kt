package hk.bbnj.findi

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import org.osmdroid.config.Configuration
import org.osmdroid.util.GeoPoint
import org.osmdroid.views.MapView
import org.osmdroid.views.overlay.Marker

class MainActivity : AppCompatActivity() {
    private lateinit var seattleMap: MapView
    private lateinit var manhattanMap: MapView
    private val seattleCenter = GeoPoint(47.6062, -122.3321)
    private val manhattanCenter = GeoPoint(40.7580, -73.9855)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().userAgentValue = packageName
        setContentView(R.layout.activity_main)

        seattleMap = findViewById(R.id.map_seattle)
        manhattanMap = findViewById(R.id.map_manhattan)

        configureMap(
            mapView = seattleMap,
            center = seattleCenter,
            title = "Downtown Seattle"
        )
        configureMap(
            mapView = manhattanMap,
            center = manhattanCenter,
            title = "Downtown Manhattan"
        )

        findViewById<android.view.View>(R.id.reset_seattle).setOnClickListener {
            seattleMap.controller.setCenter(seattleCenter)
        }
        findViewById<android.view.View>(R.id.reset_manhattan).setOnClickListener {
            manhattanMap.controller.setCenter(manhattanCenter)
        }
    }

    override fun onResume() {
        super.onResume()
        seattleMap.onResume()
        manhattanMap.onResume()
    }

    override fun onPause() {
        manhattanMap.onPause()
        seattleMap.onPause()
        super.onPause()
    }

    private fun configureMap(mapView: MapView, center: GeoPoint, title: String) {
        mapView.setMultiTouchControls(true)
        mapView.controller.setZoom(14.0)
        mapView.controller.setCenter(center)

        val marker = Marker(mapView).apply {
            position = center
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            this.title = title
        }
        mapView.overlays.add(marker)
    }
}
