package hk.bbnj.findi

import android.graphics.ColorMatrix
import android.graphics.ColorMatrixColorFilter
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
        applySnesStyle(mapView)

        val marker = Marker(mapView).apply {
            position = center
            setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM)
            this.title = title
        }
        mapView.overlays.add(marker)
    }

    private fun applySnesStyle(mapView: MapView) {
        val tilesOverlay = mapView.overlayManager.tilesOverlay ?: return
        val saturationMatrix = ColorMatrix().apply {
            setSaturation(1.6f)
        }
        val tintMatrix = ColorMatrix(
            floatArrayOf(
                1.2f, 0f, 0f, 0f, 10f,
                0f, 1.15f, 0f, 0f, 20f,
                0f, 0f, 1.35f, 0f, 30f,
                0f, 0f, 0f, 1f, 0f
            )
        )
        saturationMatrix.postConcat(tintMatrix)
        tilesOverlay.setColorFilter(ColorMatrixColorFilter(saturationMatrix))
    }
}
