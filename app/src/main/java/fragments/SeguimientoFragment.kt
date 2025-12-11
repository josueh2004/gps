package fragments

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import com.example.gps.R
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.Marker
import com.google.android.gms.maps.model.MarkerOptions
import utils.PedidoManager

class SeguimientoFragment : Fragment(), OnMapReadyCallback {
    private lateinit var googleMap: GoogleMap
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var marcadorUsuario: Marker? = null
    private var marcadorEntrega: Marker? = null
    private val PERMISSION_CODE = 101

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_seguimiento, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())

        val mapFragment = childFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        val txtEstado = view.findViewById<TextView>(R.id.txt_estado_pedido)
        val pedidoActual = PedidoManager.obtenerUltimoPedido()

        if (pedidoActual != null) {
            txtEstado.text = "Estado: ${pedidoActual.estado}\nDirección: ${pedidoActual.direccion}"
        } else {
            txtEstado.text = "No hay pedidos activos"
        }
    }

    override fun onMapReady(map: GoogleMap) {
        googleMap = map
        solicitarPermisos()
    }

    private fun solicitarPermisos() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                requireActivity(),
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                PERMISSION_CODE
            )
        } else {
            obtenerUbicacion()
        }
    }

    private fun obtenerUbicacion() {
        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                if (location != null) {
                    val ubicacionUsuario = LatLng(location.latitude, location.longitude)
                    mostrarMarcadores(ubicacionUsuario)
                }
            }
        }
    }

    private fun mostrarMarcadores(ubicacionUsuario: LatLng) {
        googleMap.clear()

        marcadorUsuario = googleMap.addMarker(
            MarkerOptions()
                .position(ubicacionUsuario)
                .title("Tu ubicación")
        )

        val pedidoActual = PedidoManager.obtenerUltimoPedido()
        if (pedidoActual != null) {
            val ubicacionEntrega = LatLng(pedidoActual.latitud, pedidoActual.longitud)
            marcadorEntrega = googleMap.addMarker(
                MarkerOptions()
                    .position(ubicacionEntrega)
                    .title("Punto de entrega")
            )

            val distancia = calcularDistancia(ubicacionUsuario, ubicacionEntrega)
            Toast.makeText(
                requireContext(),
                "Distancia: ${"%.2f".format(distancia)} km",
                Toast.LENGTH_SHORT
            ).show()

            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(ubicacionEntrega, 15f))
        }
    }

    private fun calcularDistancia(p1: LatLng, p2: LatLng): Double {
        val results = FloatArray(1)
        Location.distanceBetween(p1.latitude, p1.longitude, p2.latitude, p2.longitude, results)
        return results[0] / 1000.0
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == PERMISSION_CODE && grantResults.isNotEmpty() &&
            grantResults[0] == PackageManager.PERMISSION_GRANTED
        ) {
            obtenerUbicacion()
        }
    }
}