package net.ihago.money.api.privilegemall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetGoodsListRes extends AndroidMessage<GetGoodsListRes, Builder> {
    public static final ProtoAdapter<GetGoodsListRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGoodsListRes> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.privilegemall.GoodsInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GoodsInfo> goods;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.privilegemall.RoomBackgroundGoodsTab#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<RoomBackgroundGoodsTab> room_background_tabs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sequence;

    @WireField(adapter = "net.ihago.money.api.privilegemall.SubTypeInfo#ADAPTER", keyAdapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 21)
    public final Map<Integer, SubTypeInfo> sub_type_infos;

    public static final class Builder extends Message.Builder<GetGoodsListRes, Builder> {
        public List<GoodsInfo> goods;
        public Result result;
        public List<RoomBackgroundGoodsTab> room_background_tabs;
        public long sequence;
        public Map<Integer, SubTypeInfo> sub_type_infos;

        public Builder() {
            this.goods = Internal.newMutableList();
            this.sub_type_infos = Internal.newMutableMap();
            this.room_background_tabs = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoodsListRes build() {
            return new GetGoodsListRes(this.result, Long.valueOf(this.sequence), this.goods, this.sub_type_infos, this.room_background_tabs, super.buildUnknownFields());
        }

        public Builder goods(List<GoodsInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.goods = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder room_background_tabs(List<RoomBackgroundGoodsTab> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_background_tabs = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder sub_type_infos(Map<Integer, SubTypeInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.sub_type_infos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoodsListRes> r0 = ProtoAdapter.newMessageAdapter(GetGoodsListRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public GetGoodsListRes(Result r8, Long r9, List<GoodsInfo> r10, Map<Integer, SubTypeInfo> r11, List<RoomBackgroundGoodsTab> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetGoodsListRes(Result r2, Long r3, List<GoodsInfo> r4, Map<Integer, SubTypeInfo> r5, List<RoomBackgroundGoodsTab> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.sequence = r3;
        this.goods = Internal.immutableCopyOf("goods", r4);
        this.sub_type_infos = Internal.immutableCopyOf("sub_type_infos", r5);
        this.room_background_tabs = Internal.immutableCopyOf("room_background_tabs", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoodsListRes) == true) goto L8;
        return false;
    L8:
        GetGoodsListRes r6 = (GetGoodsListRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L21;
        if (this.goods.equals(r6.goods) == false) goto L21;
        if (this.sub_type_infos.equals(r6.sub_type_infos) == false) goto L21;
        if (this.room_background_tabs.equals(r6.room_background_tabs) == false) goto L21;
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
        Long r6 = this.sequence;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((((r5 + r3) * 37) + this.goods.hashCode()) * 37) + this.sub_type_infos.hashCode()) * 37) + this.room_background_tabs.hashCode();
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
        r0.sequence = this.sequence.longValue();
        r0.goods = Internal.copyOf(this.goods);
        r0.sub_type_infos = Internal.copyOf(this.sub_type_infos);
        r0.room_background_tabs = Internal.copyOf(this.room_background_tabs);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
