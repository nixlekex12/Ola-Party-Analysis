package net.ihago.base.api.entry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class NativePop extends AndroidMessage<NativePop, Builder> {
    public static final ProtoAdapter<NativePop> ADAPTER = null;
    public static final Parcelable.Creator<NativePop> CREATOR = null;
    public static final String DEFAULT_BTN_TXT = "";
    public static final String DEFAULT_BTN_URL = "";
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String Content;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String btn_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String btn_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    public static final class Builder extends Message.Builder<NativePop, Builder> {
        public String Content;
        public String btn_txt;
        public String btn_url;
        public String icon;
        public String title;

        public Builder() {
        }

        public Builder Content(String r1) {
            this.Content = r1;
            return this;
        }

        public Builder btn_txt(String r1) {
            this.btn_txt = r1;
            return this;
        }

        public Builder btn_url(String r1) {
            this.btn_url = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NativePop build() {
            return new NativePop(this.title, this.Content, this.icon, this.btn_txt, this.btn_url, super.buildUnknownFields());
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<NativePop> r0 = ProtoAdapter.newMessageAdapter(NativePop.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public NativePop(String r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public NativePop(String r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.title = r2;
        this.Content = r3;
        this.icon = r4;
        this.btn_txt = r5;
        this.btn_url = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NativePop) == true) goto L8;
        return false;
    L8:
        NativePop r6 = (NativePop) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L21;
        if (Internal.equals(this.Content, r6.Content) == false) goto L21;
        if (Internal.equals(this.icon, r6.icon) == false) goto L21;
        if (Internal.equals(this.btn_txt, r6.btn_txt) == false) goto L21;
        if (Internal.equals(this.btn_url, r6.btn_url) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.Content;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.btn_txt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.btn_url;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.title = this.title;
        r0.Content = this.Content;
        r0.icon = this.icon;
        r0.btn_txt = this.btn_txt;
        r0.btn_url = this.btn_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
