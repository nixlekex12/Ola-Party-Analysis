package com.applovin.impl;

/* JADX INFO: loaded from: classes.dex */
abstract class cf {
    static final String[] a = null;

    static {
        a = new String[]{"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};
    }

    public static ad a(yg r4, int r5, String r6) {
    L2:
        int r0 = r4.d();
        if (r0 >= r5) goto L9;
        int r1 = r4.j();
        if (r4.j() == 1684108385) goto L6;
        r4.f(r0 + r1);
        goto L2
    L6:
        int r7 = r4.j();
        int r2 = r4.j();
        int r3 = r1 - 16;
        byte[] r8 = new byte[r3];
        r4.a(r8, 0, r3);
        return new ad(r6, r8, r2, r7);
    L9:
        return null;
    }

    private static ao a(int r4, String r5, yg r6) {
        int r0 = r6.j();
        if (r6.j() == 1684108385) goto L5;
    L13:
        kc.d("MetadataUtil", "Failed to parse index/count attribute: " + i1.a(r4));
        return null;
    L5:
        if (r0 < 22) goto L13;
        r6.g(10);
        int r1 = r6.C();
        if (r1 <= 0) goto L13;
        String r7 = "" + r1;
        int r8 = r6.C();
        if (r8 <= 0) goto L12;
        r7 = r7 + "/" + r8;
    L12:
        return new ao(r5, null, r7);
    }

    private static s3 a(int r3, yg r4) {
        int r0 = r4.j();
        if (r4.j() != 1684108385) goto L6;
        r4.g(8);
        String r5 = r4.b(r0 - 16);
        return new s3("und", r5, r5);
    L6:
        kc.d("MetadataUtil", "Failed to parse comment attribute: " + i1.a(r3));
        return null;
    }

    private static u0 a(yg r5) {
        int r0 = r5.j();
        if (r5.j() != 1684108385) goto L17;
        int r1 = i1.b(r5.j());
        if (r1 != 13) goto L8;
        String r4 = "image/jpeg";
    L11:
        if (r4 != null) goto L15;
        String r6 = "Unrecognized cover art flags: " + r1;
    L13:
        kc.d("MetadataUtil", r6);
        return null;
    L15:
        r5.g(4);
        int r2 = r0 - 16;
        byte[] r3 = new byte[r2];
        r5.a(r3, 0, r2);
        return new u0(r4, null, 3, r3);
    L8:
        if (r1 != 14) goto L10;
        r4 = "image/png";
        goto L11
    L10:
        r4 = null;
        goto L11
    L17:
        r6 = "Failed to parse cover art attribute";
        goto L13
    }

    private static ua a(int r0, String r1, yg r2, boolean r3, boolean r4) {
        int r5 = d(r2);
        if (r4 == false) goto L6;
        r5 = Math.min(1, r5);
    L6:
        if (r5 < 0) goto L11;
        if (r3 == false) goto L10;
        return new ao(r1, null, Integer.toString(r5));
    L10:
        return new s3("und", r1, Integer.toString(r5));
    L11:
        kc.d("MetadataUtil", "Failed to parse uint8 attribute: " + i1.a(r0));
        return null;
    }

    private static ua a(yg r10, int r11) {
        String r2 = null;
        String r3 = null;
        int r4 = -1;
        int r5 = -1;
    L4:
        if (r10.d() >= r11) goto L15;
        int r6 = r10.d();
        int r7 = r10.j();
        int r8 = r10.j();
        r10.g(4);
        if (r8 == 1835360622) goto L7;
        if (r8 == 1851878757) goto L10;
        if (r8 != 1684108385) goto L14;
        r4 = r6;
        r5 = r7;
    L14:
        r10.g(r7 - 12);
        goto L4
    L10:
        r3 = r10.b(r7 - 12);
        goto L4
    L7:
        r2 = r10.b(r7 - 12);
        goto L4
    L15:
        if (r2 == null) goto L21;
        if (r3 == null) goto L21;
        if (r4 == (-1)) goto L21;
        r10.f(r4);
        r10.g(16);
        return new nb(r2, r3, r10.b(r5 - 16));
    L21:
        return null;
    }

    public static void a(int r5, we r6, we r7, d9.b r8, we... r9) {
        int r1 = 0;
        we r0 = new we(new we.b[0]);
        if (r5 != 1) goto L7;
        if (r6 != null) goto L19;
    L18:
        r6 = r0;
    L19:
        int r10 = r9.length;
    L20:
        if (r1 >= r10) goto L23;
        r6 = r6.a(r9[r1]);
        r1 = r1 + 1;
        goto L20
    L23:
        if (r6.c() <= 0) goto L31;
        r8.a(r6);
        return;
    L31:
        return;
    L7:
        if (r5 != 2) goto L18;
        if (r7 == null) goto L18;
        int r11 = 0;
    L11:
        if (r11 >= r7.c()) goto L18;
        we.b r12 = r7.a(r11);
        if ((r12 instanceof ad) == false) goto L17;
        ad r13 = (ad) r12;
        if ("com.android.capture.fps".equals(r13.a) == false) goto L17;
        r6 = new we(new we.b[]{r13});
    L17:
        r11 = r11 + 1;
        goto L11
    }

    public static void a(int r1, x9 r2, d9.b r3) {
        if (r1 == 1) goto L5;
        return;
    L5:
        if (r2.a() == false) goto L9;
        r3.e(r2.a).f(r2.b);
        return;
    }

    private static ao b(int r4, String r5, yg r6) {
        int r0 = r6.j();
        if (r6.j() != 1684108385) goto L6;
        r6.g(8);
        return new ao(r5, null, r6.b(r0 - 16));
    L6:
        kc.d("MetadataUtil", "Failed to parse text attribute: " + i1.a(r4));
        return null;
    }

    public static we.b b(yg r5) {
        int r0 = r5.d() + r5.j();
        int r1 = r5.j();
        int r2 = (r1 >> 24) & 255;
        if (r2 != 169) goto L5;
    L92:
        int r3 = 16777215 & r1;
        if (r3 != 6516084) goto L100;
        s3 r4 = a(r1, r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r4;
    L100:
        if (r3 != 7233901) goto L102;
    L150:
        ao r6 = b(r1, "TIT2", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r6;
    L102:
        if (r3 == 7631467) goto L150;
        if (r3 != 6516589) goto L107;
    L147:
        ao r7 = b(r1, "TCOM", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r7;
    L107:
        if (r3 == 7828084) goto L147;
        if (r3 != 6578553) goto L115;
        ao r8 = b(r1, "TDRC", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r8;
    L115:
        if (r3 != 4280916) goto L120;
        ao r9 = b(r1, "TPE1", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r9;
    L120:
        if (r3 != 7630703) goto L125;
        ao r10 = b(r1, "TSSE", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r10;
    L125:
        if (r3 != 6384738) goto L130;
        ao r11 = b(r1, "TALB", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r11;
    L130:
        if (r3 != 7108978) goto L135;
        ao r12 = b(r1, "USLT", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r12;
    L135:
        if (r3 != 6776174) goto L140;
        ao r13 = b(r1, "TCON", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r13;
    L140:
        if (r3 != 6779504) goto L144;
        ao r14 = b(r1, "TIT1", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r14;
    L144:
        kc.a("MetadataUtil", "Skipped unknown metadata entry: " + i1.a(r1));     // Catch: Throwable -> L97
        r5.f(r0);
        return null;
    L5:
        if (r2 == 253) goto L92;
        if (r1 != 1735291493) goto L13;
        ao r15 = c(r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r15;
    L13:
        if (r1 != 1684632427) goto L18;
        ao r16 = a(r1, "TPOS", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r16;
    L18:
        if (r1 != 1953655662) goto L23;
        ao r17 = a(r1, "TRCK", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r17;
    L23:
        if (r1 != 1953329263) goto L28;
        ua r18 = a(r1, "TBPM", r5, true, false);     // Catch: Throwable -> L97
        r5.f(r0);
        return r18;
    L28:
        if (r1 != 1668311404) goto L33;
        ua r19 = a(r1, "TCMP", r5, true, true);     // Catch: Throwable -> L97
        r5.f(r0);
        return r19;
    L33:
        if (r1 != 1668249202) goto L38;
        u0 r20 = a(r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r20;
    L38:
        if (r1 != 1631670868) goto L43;
        ao r21 = b(r1, "TPE2", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r21;
    L43:
        if (r1 != 1936682605) goto L48;
        ao r22 = b(r1, "TSOT", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r22;
    L48:
        if (r1 != 1936679276) goto L53;
        ao r23 = b(r1, "TSO2", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r23;
    L53:
        if (r1 != 1936679282) goto L58;
        ao r24 = b(r1, "TSOA", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r24;
    L58:
        if (r1 != 1936679265) goto L63;
        ao r25 = b(r1, "TSOP", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r25;
    L63:
        if (r1 != 1936679791) goto L68;
        ao r26 = b(r1, "TSOC", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r26;
    L68:
        if (r1 != 1920233063) goto L73;
        ua r27 = a(r1, "ITUNESADVISORY", r5, false, false);     // Catch: Throwable -> L97
        r5.f(r0);
        return r27;
    L73:
        if (r1 != 1885823344) goto L78;
        ua r28 = a(r1, "ITUNESGAPLESS", r5, false, true);     // Catch: Throwable -> L97
        r5.f(r0);
        return r28;
    L78:
        if (r1 != 1936683886) goto L83;
        ao r29 = b(r1, "TVSHOWSORT", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r29;
    L83:
        if (r1 != 1953919848) goto L88;
        ao r30 = b(r1, "TVSHOW", r5);     // Catch: Throwable -> L97
        r5.f(r0);
        return r30;
    L88:
        if (r1 != 757935405) goto L144;
        ua r31 = a(r5, r0);     // Catch: Throwable -> L97
        r5.f(r0);
        return r31;
    L97:
        th = move-exception;
        r5.f(r0);
        throw th;
    }

    private static ao c(yg r3) {
        int r4 = d(r3);
        if (r4 <= 0) goto L7;
        String[] r1 = a;
        if (r4 > r1.length) goto L7;
        String r5 = r1[r4 - 1];
    L8:
        if (r5 != null) goto L10;
        kc.d("MetadataUtil", "Failed to parse standard genre code");
        return null;
    L10:
        return new ao("TCON", null, r5);
    L7:
        r5 = null;
        goto L8
    }

    private static int d(yg r2) {
        r2.g(4);
        if (r2.j() != 1684108385) goto L6;
        r2.g(8);
        return r2.w();
    L6:
        kc.d("MetadataUtil", "Failed to parse uint8 attribute value");
        return -1;
    }
}
