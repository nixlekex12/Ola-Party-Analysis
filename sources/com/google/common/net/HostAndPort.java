package com.google.common.net;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.b;
import com.google.common.base.l;
import com.google.common.base.o;
import com.google.common.base.r;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class HostAndPort implements Serializable {
    private static final long serialVersionUID = 0;
    private final boolean hasBracketlessColons;
    private final String host;
    private final int port;

    private HostAndPort(String r1, int r2, boolean r3) {
        this.host = r1;
        this.port = r2;
        this.hasBracketlessColons = r3;
    }

    public static HostAndPort fromHost(String r3) {
        HostAndPort r0 = fromString(r3);
        o.k(!r0.hasPort(), "Host has a port: %s", r3);
        return r0;
    }

    public static HostAndPort fromParts(String r3, int r4) {
        o.f(isValidPort(r4), "Port out of range: %s", r4);
        HostAndPort r0 = fromString(r3);
        o.k(!r0.hasPort(), "Host has a port: %s", r3);
        return new HostAndPort(r0.host, r4, r0.hasBracketlessColons);
    }

    @CanIgnoreReturnValue
    public static HostAndPort fromString(String r8) {
        o.p(r8);
        int r1 = -1;
        boolean r2 = true;
        if (r8.startsWith("[") == false) goto L6;
        String[] r0 = getHostAndPortFromBracketedHost(r8);
        String r4 = r0[0];
        String r3 = r0[1];
    L5:
        String r5 = r4;
        boolean r6 = false;
    L16:
        if (r.b(r3) == true) goto L33;
        if (r3.startsWith("+") == false) goto L20;
    L22:
        r2 = false;
    L23:
        o.k(r2, "Unparseable port number: %s", r8);
        r1 = Integer.parseInt(r3);     // Catch: NumberFormatException -> L26
        o.k(isValidPort(r1), "Port number out of range: %s", r8);
    L27:
        if (r8.length() == 0) goto L29;
        String r9 = "Unparseable port number: ".concat(r8);
    L31:
        throw new IllegalArgumentException(r9);
    L29:
        r9 = new String("Unparseable port number: ");
        goto L31
    L20:
        if (b.c().h(r3) == false) goto L22;
    L33:
        return new HostAndPort(r5, r1, r6);
    L6:
        int r7 = r8.indexOf(58);
        if (r7 < 0) goto L11;
        int r10 = r7 + 1;
        if (r8.indexOf(58, r10) != (-1)) goto L11;
        r4 = r8.substring(0, r7);
        r3 = r8.substring(r10);
    L11:
        if (r7 < 0) goto L13;
        boolean r11 = true;
    L14:
        r5 = r8;
        r6 = r11;
        r3 = null;
        goto L16
    L13:
        r11 = false;
        goto L14
    }

    private static String[] getHostAndPortFromBracketedHost(String r8) {
        if (r8.charAt(0) != '[') goto L5;
        boolean r1 = true;
    L6:
        o.k(r1, "Bracketed host-port string must start with a bracket: %s", r8);
        int r3 = r8.indexOf(58);
        int r4 = r8.lastIndexOf(93);
        if (r3 <= (-1)) goto L10;
        if (r4 <= r3) goto L10;
        boolean r5 = true;
    L11:
        o.k(r5, "Invalid bracketed host/port: %s", r8);
        String r6 = r8.substring(1, r4);
        int r7 = r4 + 1;
        if (r7 != r8.length()) goto L16;
        return new String[]{r6, ""};
    L16:
        if (r8.charAt(r7) != ':') goto L18;
        boolean r2 = true;
    L19:
        o.k(r2, "Only a colon may follow a close bracket: %s", r8);
        int r9 = r4 + 2;
        int r10 = r9;
    L21:
        if (r10 >= r8.length()) goto L24;
        o.k(Character.isDigit(r8.charAt(r10)), "Port must be numeric: %s", r8);
        r10 = r10 + 1;
        goto L21
    L24:
        return new String[]{r6, r8.substring(r9)};
    L18:
        r2 = false;
    L10:
        r5 = false;
        goto L11
    L5:
        r1 = false;
        goto L6
    }

    private static boolean isValidPort(int r1) {
        if (r1 >= 0) goto L4;
    L6:
        return false;
    L4:
        if (r1 > 65535) goto L6;
        return true;
    }

    public boolean equals(@CheckForNull Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof HostAndPort) == false) goto L14;
        HostAndPort r6 = (HostAndPort) r5;
        if (l.a(this.host, r6.host) == true) goto L10;
    L12:
        return false;
    L10:
        if (this.port != r6.port) goto L12;
        return true;
    L14:
        return false;
    }

    public String getHost() {
        return this.host;
    }

    public int getPort() {
        o.v(hasPort());
        return this.port;
    }

    public int getPortOrDefault(int r2) {
        if (hasPort() == true) goto L5;
        return r2;
    L5:
        return this.port;
    }

    public boolean hasPort() {
        if (this.port < 0) goto L5;
        return true;
    L5:
        return false;
    }

    public int hashCode() {
        return l.b(new Object[]{this.host, Integer.valueOf(this.port)});
    }

    @CanIgnoreReturnValue
    public HostAndPort requireBracketsForIPv6() {
        o.k(!this.hasBracketlessColons, "Possible bracketless IPv6 literal: %s", this.host);
        return this;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder(this.host.length() + 8);
        if (this.host.indexOf(58) < 0) goto L5;
        r0.append('[');
        r0.append(this.host);
        r0.append(']');
    L7:
        if (hasPort() == false) goto L10;
        r0.append(':');
        r0.append(this.port);
    L10:
        return r0.toString();
    L5:
        r0.append(this.host);
        goto L7
    }

    public HostAndPort withDefaultPort(int r4) {
        o.d(isValidPort(r4));
        if (hasPort() == false) goto L6;
        return this;
    L6:
        return new HostAndPort(this.host, r4, this.hasBracketlessColons);
    }
}
