package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
final class zzakf {

    @VisibleForTesting
    static final String[] zza = null;
    public static final /* synthetic */ int zzb = 0;

    static {
        zza = new String[]{"Blues", "Classic Rock", "Country", "Dance", "Disco", "Funk", "Grunge", "Hip-Hop", "Jazz", "Metal", "New Age", "Oldies", "Other", "Pop", "R&B", "Rap", "Reggae", "Rock", "Techno", "Industrial", "Alternative", "Ska", "Death Metal", "Pranks", "Soundtrack", "Euro-Techno", "Ambient", "Trip-Hop", "Vocal", "Jazz+Funk", "Fusion", "Trance", "Classical", "Instrumental", "Acid", "House", "Game", "Sound Clip", "Gospel", "Noise", "AlternRock", "Bass", "Soul", "Punk", "Space", "Meditative", "Instrumental Pop", "Instrumental Rock", "Ethnic", "Gothic", "Darkwave", "Techno-Industrial", "Electronic", "Pop-Folk", "Eurodance", "Dream", "Southern Rock", "Comedy", "Cult", "Gangsta", "Top 40", "Christian Rap", "Pop/Funk", "Jungle", "Native American", "Cabaret", "New Wave", "Psychadelic", "Rave", "Showtunes", "Trailer", "Lo-Fi", "Tribal", "Acid Punk", "Acid Jazz", "Polka", "Retro", "Musical", "Rock & Roll", "Hard Rock", "Folk", "Folk-Rock", "National Folk", "Swing", "Fast Fusion", "Bebob", "Latin", "Revival", "Celtic", "Bluegrass", "Avantgarde", "Gothic Rock", "Progressive Rock", "Psychedelic Rock", "Symphonic Rock", "Slow Rock", "Big Band", "Chorus", "Easy Listening", "Acoustic", "Humour", "Speech", "Chanson", "Opera", "Chamber Music", "Sonata", "Symphony", "Booty Bass", "Primus", "Porn Groove", "Satire", "Slow Jam", "Club", "Tango", "Samba", "Folklore", "Ballad", "Power Ballad", "Rhythmic Soul", "Freestyle", "Duet", "Punk Rock", "Drum Solo", "A capella", "Euro-House", "Dance Hall", "Goa", "Drum & Bass", "Club-House", "Hardcore", "Terror", "Indie", "BritPop", "Afro-Punk", "Polsk Punk", "Beat", "Christian Gangsta Rap", "Heavy Metal", "Black Metal", "Crossover", "Contemporary Christian", "Christian Rock", "Merengue", "Salsa", "Thrash Metal", "Anime", "Jpop", "Synthpop", "Abstract", "Art Rock", "Baroque", "Bhangra", "Big beat", "Breakbeat", "Chillout", "Downtempo", "Dub", "EBM", "Eclectic", "Electro", "Electroclash", "Emo", "Experimental", "Garage", "Global", "IDM", "Illbient", "Industro-Goth", "Jam Band", "Krautrock", "Leftfield", "Lounge", "Math Rock", "New Romantic", "Nu-Breakz", "Post-Punk", "Post-Rock", "Psytrance", "Shoegaze", "Space Rock", "Trop Rock", "World Music", "Neoclassical", "Audiobook", "Audio theatre", "Neue Deutsche Welle", "Podcast", "Indie-Rock", "G-Funk", "Dubstep", "Garage Rock", "Psybient"};
    }

    @Nullable
    public static zzcc zza(zzfu r13) {
        int r0 = r13.zzd() + r13.zzg();
        int r1 = r13.zzg();
        int r2 = (r1 >> 24) & 255;
        zzcc r7 = null;
        if (r2 != 169) goto L5;
    L99:
        int r3 = r1 & 16777215;     // Catch: Throwable -> L105
        if (r3 != 6516084) goto L108;
        int r4 = r13.zzg();     // Catch: Throwable -> L105
        if (r13.zzg() != 1684108385) goto L104;
        r13.zzL(8);     // Catch: Throwable -> L105
        String r5 = r13.zzz(r4 - 16);     // Catch: Throwable -> L105
        r7 = new zzahk("und", r5, r5);     // Catch: Throwable -> L105
    L142:
        r13.zzK(r0);
        return r7;
    L104:
        String r6 = "Failed to parse comment attribute: ".concat(zzajo.zzf(r1));     // Catch: Throwable -> L105
    L18:
        zzfk.zzf("MetadataUtil", r6);     // Catch: Throwable -> L105
        goto L142
    L108:
        if (r3 != 7233901) goto L110;
    L140:
        String r8 = "TIT2";
    L74:
        r7 = zze(r1, r8, r13);     // Catch: Throwable -> L105
        goto L142
    L110:
        if (r3 == 7631467) goto L140;
        if (r3 != 6516589) goto L115;
    L139:
        r8 = "TCOM";
        goto L74
    L115:
        if (r3 == 7828084) goto L139;
        if (r3 != 6578553) goto L121;
        r8 = "TDRC";
        goto L74
    L121:
        if (r3 != 4280916) goto L124;
        r8 = "TPE1";
        goto L74
    L124:
        if (r3 != 7630703) goto L127;
        r8 = "TSSE";
        goto L74
    L127:
        if (r3 != 6384738) goto L130;
        r8 = "TALB";
        goto L74
    L130:
        if (r3 != 7108978) goto L133;
        r8 = "USLT";
        goto L74
    L133:
        if (r3 != 6776174) goto L136;
        r7 = zze(r1, "TCON", r13);     // Catch: Throwable -> L105
        goto L142
    L136:
        if (r3 != 6779504) goto L138;
        r8 = "TIT1";
    L138:
        zzfk.zzb("MetadataUtil", "Skipped unknown metadata entry: " + zzajo.zzf(r1));     // Catch: Throwable -> L105
        goto L142
    L5:
        if (r2 == 253) goto L99;
        if (r1 != 1735291493) goto L19;
        int r9 = zzb(r13);     // Catch: Throwable -> L105
        if (r9 > 0) goto L12;
    L14:
        String r10 = null;
    L15:
        if (r10 == null) goto L17;
        r7 = new zzahz("TCON", null, zzgbc.zzn(r10));     // Catch: Throwable -> L105
        goto L142
    L17:
        r6 = "Failed to parse standard genre code";
        goto L18
    L12:
        if (r9 > 192) goto L14;
        r10 = zza[r9 - 1];     // Catch: Throwable -> L105
        goto L15
    L19:
        int r11 = 1684632427;
        if (r1 != 1684632427) goto L23;
        String r12 = "TPOS";
    L22:
        r7 = zzd(r11, r12, r13);     // Catch: Throwable -> L105
        goto L142
    L23:
        r11 = 1953655662;
        if (r1 != 1953655662) goto L27;
        r12 = "TRCK";
        goto L22
    L27:
        if (r1 != 1953329263) goto L30;
        r7 = zzc(1953329263, "TBPM", r13, true, false);     // Catch: Throwable -> L105
        goto L142
    L30:
        if (r1 != 1668311404) goto L33;
        r7 = zzc(1668311404, "TCMP", r13, true, true);     // Catch: Throwable -> L105
        goto L142
    L33:
        if (r1 != 1668249202) goto L46;
        int r14 = r13.zzg();     // Catch: Throwable -> L105
        if (r13.zzg() != 1684108385) goto L45;
        int r15 = r13.zzg() & 16777215;     // Catch: Throwable -> L105
        if (r15 != 13) goto L39;
        String r16 = "image/jpeg";
    L42:
        if (r16 != null) goto L44;
        r6 = "Unrecognized cover art flags: " + r15;     // Catch: Throwable -> L105
        goto L18
    L44:
        r13.zzL(4);     // Catch: Throwable -> L105
        int r17 = r14 - 16;     // Catch: Throwable -> L105
        byte[] r18 = new byte[r17];     // Catch: Throwable -> L105
        r13.zzG(r18, 0, r17);     // Catch: Throwable -> L105
        r7 = new zzahc(r16, null, 3, r18);     // Catch: Throwable -> L105
        goto L142
    L39:
        if (r15 != 14) goto L41;
        r16 = "image/png";
        r15 = 14;
        goto L42
    L41:
        r16 = null;
        goto L42
    L45:
        r6 = "Failed to parse cover art attribute";
        goto L18
    L46:
        int r19 = 1631670868;
        if (r1 != 1631670868) goto L50;
        String r20 = "TPE2";
    L49:
        r7 = zze(r19, r20, r13);     // Catch: Throwable -> L105
        goto L142
    L50:
        r19 = 1936682605;
        if (r1 != 1936682605) goto L53;
        r20 = "TSOT";
        goto L49
    L53:
        r19 = 1936679276;
        if (r1 != 1936679276) goto L56;
        r20 = "TSOA";
        goto L49
    L56:
        r19 = 1936679282;
        if (r1 != 1936679282) goto L59;
        r20 = "TSOP";
        goto L49
    L59:
        r19 = 1936679265;
        if (r1 != 1936679265) goto L62;
        r20 = "TSO2";
        goto L49
    L62:
        r19 = 1936679791;
        if (r1 != 1936679791) goto L66;
        r20 = "TSOC";
        goto L49
    L66:
        if (r1 != 1920233063) goto L69;
        r7 = zzc(1920233063, "ITUNESADVISORY", r13, false, false);     // Catch: Throwable -> L105
        goto L142
    L69:
        if (r1 != 1885823344) goto L72;
        r7 = zzc(1885823344, "ITUNESGAPLESS", r13, false, true);     // Catch: Throwable -> L105
        goto L142
    L72:
        if (r1 != 1936683886) goto L76;
        r1 = 1936683886;
        r8 = "TVSHOWSORT";
        goto L74
    L76:
        if (r1 != 1953919848) goto L79;
        r1 = 1953919848;
        r8 = "TVSHOW";
        goto L74
    L79:
        if (r1 != 757935405) goto L138;
        String r21 = null;
        String r22 = null;
        int r23 = -1;
        int r24 = -1;
    L82:
        if (r13.zzd() >= r0) goto L94;
        int r25 = r13.zzd();     // Catch: Throwable -> L105
        int r26 = r13.zzg();     // Catch: Throwable -> L105
        int r110 = r13.zzg();     // Catch: Throwable -> L105
        r13.zzL(4);     // Catch: Throwable -> L105
        if (r110 == 1835360622) goto L85;
        int r111 = r26 - 12;     // Catch: Throwable -> L105
        if (r110 == 1851878757) goto L88;
        if (r110 != 1684108385) goto L91;
        r24 = r26;
    L91:
        if (r110 != 1684108385) goto L93;
        r23 = r25;
    L93:
        r13.zzL(r111);     // Catch: Throwable -> L105
        goto L82
    L88:
        r22 = r13.zzz(r111);     // Catch: Throwable -> L105
        goto L82
    L85:
        r21 = r13.zzz(r26 - 12);     // Catch: Throwable -> L105
        goto L82
    L94:
        if (r21 == null) goto L142;
        if (r22 == null) goto L142;
        if (r23 == (-1)) goto L142;
        r13.zzK(r23);     // Catch: Throwable -> L105
        r13.zzL(16);     // Catch: Throwable -> L105
        r7 = new zzaht(r21, r22, r13.zzz(r24 - 16));     // Catch: Throwable -> L105
    L105:
        th = move-exception;
        r13.zzK(r0);
        throw th;
    }

    private static int zzb(zzfu r3) {
        int r0 = r3.zzg();
        if (r3.zzg() != 1684108385) goto L23;
        r3.zzL(8);
        int r1 = r0 - 16;
        if (r1 == 1) goto L22;
        if (r1 == 2) goto L20;
        if (r1 == 3) goto L18;
        if (r1 != 4) goto L23;
        if ((r3.zzf() & TJ.FLAG_FORCESSE3) != 0) goto L23;
        return r3.zzp();
    L18:
        return r3.zzo();
    L20:
        return r3.zzq();
    L22:
        return r3.zzm();
    L23:
        zzfk.zzf("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    @Nullable
    private static zzahr zzc(int r0, String r1, zzfu r2, boolean r3, boolean r4) {
        int r5 = zzb(r2);
        if (r4 == false) goto L6;
        r5 = Math.min(1, r5);
    L6:
        if (r5 < 0) goto L11;
        if (r3 == false) goto L10;
        return new zzahz(r1, null, zzgbc.zzn(Integer.toString(r5)));
    L10:
        return new zzahk("und", r1, Integer.toString(r5));
    L11:
        zzfk.zzf("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzajo.zzf(r0)));
        return null;
    }

    @Nullable
    private static zzahz zzd(int r4, String r5, zzfu r6) {
        int r0 = r6.zzg();
        if (r6.zzg() == 1684108385) goto L5;
    L13:
        zzfk.zzf("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzajo.zzf(r4)));
        return null;
    L5:
        if (r0 < 22) goto L13;
        r6.zzL(10);
        int r1 = r6.zzq();
        if (r1 <= 0) goto L13;
        StringBuilder r7 = new StringBuilder();
        r7.append(r1);
        String r8 = r7.toString();
        int r9 = r6.zzq();
        if (r9 <= 0) goto L12;
        r8 = r8 + "/" + r9;
    L12:
        return new zzahz(r5, null, zzgbc.zzn(r8));
    }

    @Nullable
    private static zzahz zze(int r4, String r5, zzfu r6) {
        int r0 = r6.zzg();
        if (r6.zzg() != 1684108385) goto L6;
        r6.zzL(8);
        return new zzahz(r5, null, zzgbc.zzn(r6.zzz(r0 - 16)));
    L6:
        zzfk.zzf("MetadataUtil", "Failed to parse text attribute: ".concat(zzajo.zzf(r4)));
        return null;
    }
}
