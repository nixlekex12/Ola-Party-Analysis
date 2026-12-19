package net.ihago.ktv.api.biz;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum Uri extends Enum<Uri> implements WireEnum {
    private static final /* synthetic */ Uri[] $VALUES = null;
    public static final ProtoAdapter<Uri> ADAPTER = null;
    public static final Uri KUriBroadcastTransmissionNotify = null;
    public static final Uri KUriSwitchAVModeNotify = null;
    public static final Uri UNRECOGNIZED = null;
    public static final Uri kUriAddSongNotify = null;
    public static final Uri kUriAudioPositionNotify = null;
    public static final Uri kUriDelSongNotify = null;
    public static final Uri kUriDragSortNotify = null;
    public static final Uri kUriNotUse = null;
    public static final Uri kUriPauseNotify = null;
    public static final Uri kUriSongSetTopNotify = null;
    public static final Uri kUriStartSingNotify = null;
    public static final Uri kUriTerminateSongNotify = null;
    private final int value;

    static {
        Uri r0 = new Uri("kUriNotUse", 0, 0);
        kUriNotUse = r0;
        Uri r1 = new Uri("kUriAddSongNotify", 1, 1);
        kUriAddSongNotify = r1;
        Uri r3 = new Uri("kUriSongSetTopNotify", 2, 2);
        kUriSongSetTopNotify = r3;
        Uri r5 = new Uri("kUriDelSongNotify", 3, 3);
        kUriDelSongNotify = r5;
        Uri r7 = new Uri("kUriStartSingNotify", 4, 4);
        kUriStartSingNotify = r7;
        Uri r9 = new Uri("kUriPauseNotify", 5, 5);
        kUriPauseNotify = r9;
        Uri r11 = new Uri("kUriTerminateSongNotify", 6, 6);
        kUriTerminateSongNotify = r11;
        Uri r13 = new Uri("kUriAudioPositionNotify", 7, 7);
        kUriAudioPositionNotify = r13;
        Uri r15 = new Uri("KUriBroadcastTransmissionNotify", 8, 8);
        KUriBroadcastTransmissionNotify = r15;
        Uri r14 = new Uri("KUriSwitchAVModeNotify", 9, 9);
        KUriSwitchAVModeNotify = r14;
        Uri r12 = new Uri("kUriDragSortNotify", 10, 10);
        kUriDragSortNotify = r12;
        Uri r10 = new Uri("UNRECOGNIZED", 11, -1);
        UNRECOGNIZED = r10;
        $VALUES = new Uri[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10};
        ADAPTER = ProtoAdapter.newEnumAdapter(Uri.class);
    }

    private Uri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static Uri fromValue(int r0) {
        switch(r0) {
            case 0: goto L26;
            case 1: goto L24;
            case 2: goto L22;
            case 3: goto L20;
            case 4: goto L18;
            case 5: goto L16;
            case 6: goto L14;
            case 7: goto L12;
            case 8: goto L10;
            case 9: goto L8;
            case 10: goto L6;
            default: goto L4;
        };
    L4:
        return UNRECOGNIZED;
    L6:
        return kUriDragSortNotify;
    L8:
        return KUriSwitchAVModeNotify;
    L10:
        return KUriBroadcastTransmissionNotify;
    L12:
        return kUriAudioPositionNotify;
    L14:
        return kUriTerminateSongNotify;
    L16:
        return kUriPauseNotify;
    L18:
        return kUriStartSingNotify;
    L20:
        return kUriDelSongNotify;
    L22:
        return kUriSongSetTopNotify;
    L24:
        return kUriAddSongNotify;
    L26:
        return kUriNotUse;
    }

    public static Uri valueOf(String r1) {
        return (Uri) Enum.valueOf(Uri.class, r1);
    }

    public static Uri[] values() {
        return (Uri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
