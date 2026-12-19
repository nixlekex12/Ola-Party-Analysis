package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRedPointBannerIdsRes extends AndroidMessage<GetRedPointBannerIdsRes, Builder> {
    public static final ProtoAdapter<GetRedPointBannerIdsRes> ADAPTER = null;
    public static final Parcelable.Creator<GetRedPointBannerIdsRes> CREATOR = null;
    public static final String DEFAULT_SHOW_OUT_BANNER_IDS = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String show_out_banner_ids;

    public static final class Builder extends Message.Builder<GetRedPointBannerIdsRes, Builder> {
        public Result result;
        public String show_out_banner_ids;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRedPointBannerIdsRes build() {
            return new GetRedPointBannerIdsRes(this.result, this.show_out_banner_ids, super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder show_out_banner_ids(String r1) {
            this.show_out_banner_ids = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetRedPointBannerIdsRes> r0 = ProtoAdapter.newMessageAdapter(GetRedPointBannerIdsRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetRedPointBannerIdsRes(Result r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRedPointBannerIdsRes(Result r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.result = r2;
        this.show_out_banner_ids = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRedPointBannerIdsRes) == true) goto L8;
        return false;
    L8:
        GetRedPointBannerIdsRes r6 = (GetRedPointBannerIdsRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L15;
        if (Internal.equals(this.show_out_banner_ids, r6.show_out_banner_ids) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.show_out_banner_ids;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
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
        r0.show_out_banner_ids = this.show_out_banner_ids;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
