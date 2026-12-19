package net.ihago.gangup.api.mission;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntryRes extends AndroidMessage<GetEntryRes, Builder> {
    public static final ProtoAdapter<GetEntryRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntryRes> CREATOR = null;
    public static final String DEFAULT_BTN_TXT = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final Boolean DEFAULT_SHOW = null;
    public static final Long DEFAULT_SHOW_LIMIT = null;
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 14)
    public final String btn_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 50)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String jump_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean show;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 15)
    public final Long show_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 13)
    public final String title;

    public static final class Builder extends Message.Builder<GetEntryRes, Builder> {
        public String btn_txt;
        public Map<String, String> ext;
        public String icon;
        public String jump_url;
        public Result result;
        public boolean show;
        public long show_limit;
        public String title;

        public Builder() {
            this.ext = Internal.newMutableMap();
        }

        public Builder btn_txt(String r1) {
            this.btn_txt = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntryRes build() {
            return new GetEntryRes(this.result, Boolean.valueOf(this.show), this.icon, this.jump_url, this.title, this.btn_txt, Long.valueOf(this.show_limit), this.ext, super.buildUnknownFields());
        }

        public Builder ext(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.ext = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show(Boolean r1) {
            this.show = r1.booleanValue();
            return this;
        }

        public Builder show_limit(Long r3) {
            this.show_limit = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntryRes> r0 = ProtoAdapter.newMessageAdapter(GetEntryRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SHOW = Boolean.FALSE;
        DEFAULT_SHOW_LIMIT = 0L;
    }

    public GetEntryRes(Result r11, Boolean r12, String r13, String r14, String r15, String r16, Long r17, Map<String, String> r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public GetEntryRes(Result r2, Boolean r3, String r4, String r5, String r6, String r7, Long r8, Map<String, String> r9, ByteString r10) {
        super(ADAPTER, r10);
        this.result = r2;
        this.show = r3;
        this.icon = r4;
        this.jump_url = r5;
        this.title = r6;
        this.btn_txt = r7;
        this.show_limit = r8;
        this.ext = Internal.immutableCopyOf("ext", r9);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntryRes) == true) goto L8;
        return false;
    L8:
        GetEntryRes r6 = (GetEntryRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L27;
        if (Internal.equals(this.show, r6.show) == false) goto L27;
        if (Internal.equals(this.icon, r6.icon) == false) goto L27;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L27;
        if (Internal.equals(this.title, r6.title) == false) goto L27;
        if (Internal.equals(this.btn_txt, r6.btn_txt) == false) goto L27;
        if (Internal.equals(this.show_limit, r6.show_limit) == false) goto L27;
        if (this.ext.equals(r6.ext) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.show;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.icon;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.title;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.btn_txt;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.show_limit;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = ((r20 + r3) * 37) + this.ext.hashCode();
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.show = this.show.booleanValue();
        r0.icon = this.icon;
        r0.jump_url = this.jump_url;
        r0.title = this.title;
        r0.btn_txt = this.btn_txt;
        r0.show_limit = this.show_limit.longValue();
        r0.ext = Internal.copyOf(this.ext);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
