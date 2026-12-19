package net.ihago.money.api.giftwall;

import android.os.Parcelable;
import biz.UserInfo;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SvgaNotify extends AndroidMessage<SvgaNotify, Builder> {
    public static final ProtoAdapter<SvgaNotify> ADAPTER = null;
    public static final Parcelable.Creator<SvgaNotify> CREATOR = null;
    public static final String DEFAULT_STATIC_ICON = "";
    public static final String DEFAULT_SVGA_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 4)
    public final UserInfo recv_info;

    @WireField(adapter = "biz.UserInfo#ADAPTER", tag = 3)
    public final UserInfo send_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String static_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String svga_url;

    public static final class Builder extends Message.Builder<SvgaNotify, Builder> {
        public UserInfo recv_info;
        public UserInfo send_info;
        public String static_icon;
        public String svga_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SvgaNotify build() {
            return new SvgaNotify(this.svga_url, this.static_icon, this.send_info, this.recv_info, super.buildUnknownFields());
        }

        public Builder recv_info(UserInfo r1) {
            this.recv_info = r1;
            return this;
        }

        public Builder send_info(UserInfo r1) {
            this.send_info = r1;
            return this;
        }

        public Builder static_icon(String r1) {
            this.static_icon = r1;
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SvgaNotify> r0 = ProtoAdapter.newMessageAdapter(SvgaNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public SvgaNotify(String r7, String r8, UserInfo r9, UserInfo r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public SvgaNotify(String r2, String r3, UserInfo r4, UserInfo r5, ByteString r6) {
        super(ADAPTER, r6);
        this.svga_url = r2;
        this.static_icon = r3;
        this.send_info = r4;
        this.recv_info = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SvgaNotify) == true) goto L8;
        return false;
    L8:
        SvgaNotify r6 = (SvgaNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L19;
        if (Internal.equals(this.static_icon, r6.static_icon) == false) goto L19;
        if (Internal.equals(this.send_info, r6.send_info) == false) goto L19;
        if (Internal.equals(this.recv_info, r6.recv_info) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.svga_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.static_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        UserInfo r9 = this.send_info;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        UserInfo r12 = this.recv_info;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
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
        r0.svga_url = this.svga_url;
        r0.static_icon = this.static_icon;
        r0.send_info = this.send_info;
        r0.recv_info = this.recv_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
