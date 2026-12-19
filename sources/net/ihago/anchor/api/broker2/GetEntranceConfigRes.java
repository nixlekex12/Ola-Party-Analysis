package net.ihago.anchor.api.broker2;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetEntranceConfigRes extends AndroidMessage<GetEntranceConfigRes, Builder> {
    public static final ProtoAdapter<GetEntranceConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_HAS = null;
    public static final Boolean DEFAULT_HAS_RED_POINT = null;
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_TITLE = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean has_red_point;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String icon;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String url;

    public static final class Builder extends Message.Builder<GetEntranceConfigRes, Builder> {
        public boolean has;
        public boolean has_red_point;
        public String icon;
        public Result result;
        public String title;
        public String url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceConfigRes build() {
            return new GetEntranceConfigRes(this.result, Boolean.valueOf(this.has), this.url, this.title, this.icon, Boolean.valueOf(this.has_red_point), super.buildUnknownFields());
        }

        public Builder has(Boolean r1) {
            this.has = r1.booleanValue();
            return this;
        }

        public Builder has_red_point(Boolean r1) {
            this.has_red_point = r1.booleanValue();
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetEntranceConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_HAS = r1;
        DEFAULT_HAS_RED_POINT = r1;
    }

    public GetEntranceConfigRes(Result r9, Boolean r10, String r11, String r12, String r13, Boolean r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetEntranceConfigRes(Result r2, Boolean r3, String r4, String r5, String r6, Boolean r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.has = r3;
        this.url = r4;
        this.title = r5;
        this.icon = r6;
        this.has_red_point = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceConfigRes) == true) goto L8;
        return false;
    L8:
        GetEntranceConfigRes r6 = (GetEntranceConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.has, r6.has) == false) goto L23;
        if (Internal.equals(this.url, r6.url) == false) goto L23;
        if (Internal.equals(this.title, r6.title) == false) goto L23;
        if (Internal.equals(this.icon, r6.icon) == false) goto L23;
        if (Internal.equals(this.has_red_point, r6.has_red_point) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.has;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.title;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.icon;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Boolean r18 = this.has_red_point;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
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
        r0.has = this.has.booleanValue();
        r0.url = this.url;
        r0.title = this.title;
        r0.icon = this.icon;
        r0.has_red_point = this.has_red_point.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
