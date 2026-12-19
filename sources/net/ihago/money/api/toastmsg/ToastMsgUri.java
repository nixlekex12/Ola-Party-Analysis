package net.ihago.money.api.toastmsg;

import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;

/* JADX INFO: loaded from: classes11.dex */
public final enum ToastMsgUri extends Enum<ToastMsgUri> implements WireEnum {
    private static final /* synthetic */ ToastMsgUri[] $VALUES = null;
    public static final ProtoAdapter<ToastMsgUri> ADAPTER = null;
    public static final ToastMsgUri UNRECOGNIZED = null;
    public static final ToastMsgUri kUriNone = null;
    public static final ToastMsgUri kUriToastMsg = null;
    private final int value;

    static {
        ToastMsgUri r0 = new ToastMsgUri("kUriNone", 0, 0);
        kUriNone = r0;
        ToastMsgUri r1 = new ToastMsgUri("kUriToastMsg", 1, 1);
        kUriToastMsg = r1;
        ToastMsgUri r3 = new ToastMsgUri("UNRECOGNIZED", 2, -1);
        UNRECOGNIZED = r3;
        $VALUES = new ToastMsgUri[]{r0, r1, r3};
        ADAPTER = ProtoAdapter.newEnumAdapter(ToastMsgUri.class);
    }

    private ToastMsgUri(String r1, int r2, int r3) {
        super(r1, r2);
        this.value = r3;
    }

    public static ToastMsgUri fromValue(int r1) {
        if (r1 == 0) goto L10;
        if (r1 == 1) goto L8;
        return UNRECOGNIZED;
    L8:
        return kUriToastMsg;
    L10:
        return kUriNone;
    }

    public static ToastMsgUri valueOf(String r1) {
        return (ToastMsgUri) Enum.valueOf(ToastMsgUri.class, r1);
    }

    public static ToastMsgUri[] values() {
        return (ToastMsgUri[]) $VALUES.clone();
    }

    @Override // com.squareup.wire.WireEnum
    public int getValue() {
        return this.value;
    }
}
