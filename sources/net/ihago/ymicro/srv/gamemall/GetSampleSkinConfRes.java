package net.ihago.ymicro.srv.gamemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetSampleSkinConfRes extends AndroidMessage<GetSampleSkinConfRes, Builder> {
    public static final ProtoAdapter<GetSampleSkinConfRes> ADAPTER = null;
    public static final Parcelable.Creator<GetSampleSkinConfRes> CREATOR = null;
    public static final Long DEFAULT_AD_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long ad_id;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.ymicro.srv.gamemall.SampleInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<SampleInfo> skins;

    public static final class Builder extends Message.Builder<GetSampleSkinConfRes, Builder> {
        public long ad_id;
        public Result result;
        public List<SampleInfo> skins;

        public Builder() {
            this.skins = Internal.newMutableList();
        }

        public Builder ad_id(Long r3) {
            this.ad_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetSampleSkinConfRes build() {
            return new GetSampleSkinConfRes(this.result, this.skins, Long.valueOf(this.ad_id), super.buildUnknownFields());
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder skins(List<SampleInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.skins = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetSampleSkinConfRes> r0 = ProtoAdapter.newMessageAdapter(GetSampleSkinConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AD_ID = 0L;
    }

    public GetSampleSkinConfRes(Result r2, List<SampleInfo> r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetSampleSkinConfRes(Result r2, List<SampleInfo> r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.skins = Internal.immutableCopyOf("skins", r3);
        this.ad_id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetSampleSkinConfRes) == true) goto L8;
        return false;
    L8:
        GetSampleSkinConfRes r6 = (GetSampleSkinConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.skins.equals(r6.skins) == false) goto L17;
        if (Internal.equals(this.ad_id, r6.ad_id) == false) goto L17;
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
        int r5 = (((r1 + r4) * 37) + this.skins.hashCode()) * 37;
        Long r6 = this.ad_id;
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
        r0.skins = Internal.copyOf(this.skins);
        r0.ad_id = this.ad_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
