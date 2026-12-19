package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetAnchorInfoRes extends AndroidMessage<GetAnchorInfoRes, Builder> {
    public static final ProtoAdapter<GetAnchorInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetAnchorInfoRes> CREATOR = null;
    public static final String DEFAULT_NICK_ICON_URL = "";
    public static final Long DEFAULT_STARRY_LEVEL = null;
    public static final Long DEFAULT_STARRY_TOTAL = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public final String nick_icon_url;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long starry_level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long starry_total;

    public static final class Builder extends Message.Builder<GetAnchorInfoRes, Builder> {
        public String nick_icon_url;
        public Result result;
        public long starry_level;
        public long starry_total;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetAnchorInfoRes build() {
            return new GetAnchorInfoRes(this.result, Long.valueOf(this.starry_level), this.nick_icon_url, Long.valueOf(this.starry_total), super.buildUnknownFields());
        }

        public Builder nick_icon_url(String r1) {
            this.nick_icon_url = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder starry_level(Long r3) {
            this.starry_level = r3.longValue();
            return this;
        }

        public Builder starry_total(Long r3) {
            this.starry_total = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetAnchorInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetAnchorInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_STARRY_LEVEL = 0L;
        DEFAULT_STARRY_TOTAL = 0L;
    }

    public GetAnchorInfoRes(Result r7, Long r8, String r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetAnchorInfoRes(Result r2, Long r3, String r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.starry_level = r3;
        this.nick_icon_url = r4;
        this.starry_total = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetAnchorInfoRes) == true) goto L8;
        return false;
    L8:
        GetAnchorInfoRes r6 = (GetAnchorInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.starry_level, r6.starry_level) == false) goto L19;
        if (Internal.equals(this.nick_icon_url, r6.nick_icon_url) == false) goto L19;
        if (Internal.equals(this.starry_total, r6.starry_total) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.starry_level;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.nick_icon_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.starry_total;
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
        r0.result = this.result;
        r0.starry_level = this.starry_level.longValue();
        r0.nick_icon_url = this.nick_icon_url;
        r0.starry_total = this.starry_total.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
