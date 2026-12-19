package net.ihago.money.api.comnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ToastMsg extends AndroidMessage<ToastMsg, Builder> {
    public static final ProtoAdapter<ToastMsg> ADAPTER = null;
    public static final Parcelable.Creator<ToastMsg> CREATOR = null;
    public static final String DEFAULT_MSG = "";
    public static final Boolean DEFAULT_NEED_ACK = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.comnotify.AckInfo#ADAPTER", tag = 11)
    public final AckInfo ack_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 20)
    public final List<String> android_black_windows;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String msg;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean need_ack;

    public static final class Builder extends Message.Builder<ToastMsg, Builder> {
        public AckInfo ack_info;
        public List<String> android_black_windows;
        public String msg;
        public boolean need_ack;

        public Builder() {
            this.android_black_windows = Internal.newMutableList();
        }

        public Builder ack_info(AckInfo r1) {
            this.ack_info = r1;
            return this;
        }

        public Builder android_black_windows(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.android_black_windows = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ToastMsg build() {
            return new ToastMsg(this.msg, Boolean.valueOf(this.need_ack), this.ack_info, this.android_black_windows, super.buildUnknownFields());
        }

        public Builder msg(String r1) {
            this.msg = r1;
            return this;
        }

        public Builder need_ack(Boolean r1) {
            this.need_ack = r1.booleanValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ToastMsg> r0 = ProtoAdapter.newMessageAdapter(ToastMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEED_ACK = Boolean.FALSE;
    }

    public ToastMsg(String r7, Boolean r8, AckInfo r9, List<String> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ToastMsg(String r2, Boolean r3, AckInfo r4, List<String> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.msg = r2;
        this.need_ack = r3;
        this.ack_info = r4;
        this.android_black_windows = Internal.immutableCopyOf("android_black_windows", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ToastMsg) == true) goto L8;
        return false;
    L8:
        ToastMsg r6 = (ToastMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.msg, r6.msg) == false) goto L19;
        if (Internal.equals(this.need_ack, r6.need_ack) == false) goto L19;
        if (Internal.equals(this.ack_info, r6.ack_info) == false) goto L19;
        if (this.android_black_windows.equals(r6.android_black_windows) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.msg;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.need_ack;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        AckInfo r9 = this.ack_info;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.android_black_windows.hashCode();
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.msg = this.msg;
        r0.need_ack = this.need_ack.booleanValue();
        r0.ack_info = this.ack_info;
        r0.android_black_windows = Internal.copyOf(this.android_black_windows);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
