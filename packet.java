package ArrayQueue;

public class packet {
    private static int counter = 101;

    private String packetId;
    private String sourceIp;
    private String destinationIp;
    private String protocol;


    public packet(){
        packetId="P101";
        sourceIp="192.168.1.10";
        destinationIp="192.168.1.20";
        protocol="TCP";
    }
    public packet(String packetId, String sourceIp, String destinationIp, String protocol) {
        this.packetId = packetId;
        this.sourceIp = sourceIp;
        this.destinationIp = destinationIp;
        this.protocol = protocol;
    }

    //
    public packet(String sourceIp, String destinationIp, String protocol) {
        if (!isValidIPv4(sourceIp))
            throw new IllegalArgumentException("Invalid source IP: " + sourceIp);
        if (!isValidIPv4(destinationIp))
            throw new IllegalArgumentException("Invalid destination IP: " + destinationIp);
        if (!isValidProtocol(protocol))
            throw new IllegalArgumentException("Invalid protocol: " + protocol + " (use TCP, UDP or ICMP)");

        this.packetId = "P" + counter;     // unique ID, only used for valid packets
        counter++;
        this.sourceIp = sourceIp;
        this.destinationIp = destinationIp;
        this.protocol = protocol.toUpperCase();
    }

    // ipv4 check
    public static boolean isValidIPv4(String ip) {
        String[] parts = ip.split("\\.");
        if (parts.length != 4)
            return false;
        for (int i = 0; i < parts.length; i++) {
            try {
                int number = Integer.parseInt(parts[i]);
                if (number < 0 || number > 255)
                    return false;
            } catch (NumberFormatException e) {
                return false;
            }
        }
        return true;
    }

    // protocol check
    public static boolean isValidProtocol(String protocol) {
        return protocol.equalsIgnoreCase("TCP")
                || protocol.equalsIgnoreCase("UDP")
                || protocol.equalsIgnoreCase("ICMP");
    }

    public String getPacketId() {
        return packetId;
    }

    public void setPacketId(String packetId) {
        this.packetId = packetId;
    }

    public String getSourceIp() {
        return sourceIp;
    }

    public void setSourceIp(String sourceIp) {
        this.sourceIp = sourceIp;
    }

    public String getDestinationIp() {
        return destinationIp;
    }

    public void setDestinationIp(String destinationIp) {
        this.destinationIp = destinationIp;
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }



}