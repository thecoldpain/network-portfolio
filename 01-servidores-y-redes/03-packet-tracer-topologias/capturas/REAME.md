# Capturas – Redes y Cisco Packet Tracer

Evidencias de configuración y pruebas en Packet Tracer.

## Contenido
- **Cableado y dispositivos:** categorías Cat 5e/6/6A, normas T568A/B, conectores RJ45/Keystone/Patch cord; switch Cisco WS-C2960-24TT-L y router ISR4321/K9.
- **Servicios y DNS:** servidor con IP estática (`192.168.100.1`) y prueba `ping` a `srv-hotel.hotel.local`.
- **Red inalámbrica:** Access Point `primary suite` (SSID `Hotel-Wifi`, WPA2-PSK/AES) y cliente wireless conectado.
- **VLAN / switching:** `show vlan brief`, `show interface status`, `show interfaces trunk` (VLANs 10, 20, 30, 40, 50; enlace 802.1q).
- **Enrutamiento inter-VLAN (Router-on-a-Stick):** subinterfaces `Gig0/0/0.10`–`.50`, `show ip interface brief` y `show ip route`.
- **Clientes y servidor por VLAN:** PC VLAN 30 por DHCP, servidor VLAN 100 estático, laptop VLAN 200 por DHCP y estática.
- **Pruebas de conectividad:** ping a gateway `192.168.200.1`, loopback `127.0.0.1` y pruebas inter-VLAN.
