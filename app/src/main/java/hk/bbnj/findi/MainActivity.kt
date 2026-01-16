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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Configuration.getInstance().userAgentValue = packageName
        setContentView(R.layout.activity_main)

        seattleMap = findViewById(R.id.map_seattle)
        manhattanMap = findViewById(R.id.map_manhattan)

        configureMap(
            mapView = seattleMap,
            center = GeoPoint(47.6062, -122.3321),
            title = "Downtown Seattle"
        )
        configureMap(
            mapView = manhattanMap,
            center = GeoPoint(40.7580, -73.9855),
            title = "Downtown Manhattan"
        )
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
