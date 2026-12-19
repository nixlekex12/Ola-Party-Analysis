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
public final class PopNotifyMsg extends AndroidMessage<PopNotifyMsg, Builder> {
    public static final ProtoAdapter<PopNotifyMsg> ADAPTER = null;
    public static final Parcelable.Creator<PopNotifyMsg> CREATOR = null;
    public static final String DEFAULT_BG_COLOR = "";
    public static final Boolean DEFAULT_NEED_ACK = null;
    public static final String DEFAULT_POP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.comnotify.AckInfo#ADAPTER", tag = 11)
    public final AckInfo ack_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 20)
    public final List<String> android_black_windows;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String bg_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean need_ack;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pop_url;

    public static final class Builder extends Message.Builder<PopNotifyMsg, Builder> {
        public AckInfo ack_info;
        public List<String> android_black_windows;
        public String bg_color;
        public boolean need_ack;
        public String pop_url;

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

        public Builder bg_color(String r1) {
            this.bg_color = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PopNotifyMsg build() {
            return new PopNotifyMsg(this.pop_url, this.bg_color, Boolean.valueOf(this.need_ack), this.ack_info, this.android_black_windows, super.buildUnknownFields());
        }

        public Builder need_ack(Boolean r1) {
            this.need_ack = r1.booleanValue();
            return this;
        }

        public Builder pop_url(String r1) {
            this.pop_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<PopNotifyMsg> r0 = ProtoAdapter.newMessageAdapter(PopNotifyMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_NEED_ACK = Boolean.FALSE;
    }

    public PopNotifyMsg(String r8, String r9, Boolean r10, AckInfo r11, List<String> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public PopNotifyMsg(String r2, String r3, Boolean r4, AckInfo r5, List<String> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.pop_url = r2;
        this.bg_color = r3;
        this.need_ack = r4;
        this.ack_info = r5;
        this.android_black_windows = Internal.immutableCopyOf("android_black_windows", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PopNotifyMsg) == true) goto L8;
        return false;
    L8:
        PopNotifyMsg r6 = (PopNotifyMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.pop_url, r6.pop_url) == false) goto L21;
        if (Internal.equals(this.bg_color, r6.bg_color) == false) goto L21;
        if (Internal.equals(this.need_ack, r6.need_ack) == false) goto L21;
        if (Internal.equals(this.ack_info, r6.ack_info) == false) goto L21;
        if (this.android_black_windows.equals(r6.android_black_windows) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pop_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.bg_color;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.need_ack;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        AckInfo r12 = this.ack_info;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = ((r11 + r3) * 37) + this.android_black_windows.hashCode();
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pop_url = this.pop_url;
        r0.bg_color = this.bg_color;
        r0.need_ack = this.need_ack.booleanValue();
        r0.ack_info = this.ack_info;
        r0.android_black_windows = Internal.copyOf(this.android_black_windows);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
