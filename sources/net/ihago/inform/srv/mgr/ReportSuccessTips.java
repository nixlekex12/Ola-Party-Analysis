package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportSuccessTips extends AndroidMessage<ReportSuccessTips, Builder> {
    public static final ProtoAdapter<ReportSuccessTips> ADAPTER = null;
    public static final Parcelable.Creator<ReportSuccessTips> CREATOR = null;
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_RULES_TXT = "";
    public static final String DEFAULT_RULES_URL = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String rules_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String rules_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String title;

    public static final class Builder extends Message.Builder<ReportSuccessTips, Builder> {
        public String content;
        public String rules_txt;
        public String rules_url;
        public String title;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportSuccessTips build() {
            return new ReportSuccessTips(this.title, this.content, this.rules_txt, this.rules_url, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder rules_txt(String r1) {
            this.rules_txt = r1;
            return this;
        }

        public Builder rules_url(String r1) {
            this.rules_url = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportSuccessTips> r0 = ProtoAdapter.newMessageAdapter(ReportSuccessTips.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public ReportSuccessTips(String r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ReportSuccessTips(String r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.title = r2;
        this.content = r3;
        this.rules_txt = r4;
        this.rules_url = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportSuccessTips) == true) goto L8;
        return false;
    L8:
        ReportSuccessTips r6 = (ReportSuccessTips) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.title, r6.title) == false) goto L19;
        if (Internal.equals(this.content, r6.content) == false) goto L19;
        if (Internal.equals(this.rules_txt, r6.rules_txt) == false) goto L19;
        if (Internal.equals(this.rules_url, r6.rules_url) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.title;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.content;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.rules_txt;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.rules_url;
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
        r0.title = this.title;
        r0.content = this.content;
        r0.rules_txt = this.rules_txt;
        r0.rules_url = this.rules_url;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
