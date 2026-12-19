package net.ihago.space.ktv.popularity;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetUserRankPageRes extends AndroidMessage<GetUserRankPageRes, Builder> {
    public static final ProtoAdapter<GetUserRankPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserRankPageRes> CREATOR = null;
    public static final Long DEFAULT_REMAIN_SECS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    /* JADX INFO: renamed from: me, reason: collision with root package name */
    @WireField(adapter = "net.ihago.space.ktv.popularity.RankItem#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final RankItem f1041me;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "net.ihago.space.ktv.popularity.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<RankItem> rank_items;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long remain_secs;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserRankPageRes, Builder> {

        /* JADX INFO: renamed from: me, reason: collision with root package name */
        public RankItem f1042me;
        public Page page;
        public List<RankItem> rank_items;
        public long remain_secs;
        public Result result;

        public Builder() {
            this.rank_items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserRankPageRes build() {
            return new GetUserRankPageRes(this.result, this.page, Long.valueOf(this.remain_secs), this.rank_items, this.f1042me, super.buildUnknownFields());
        }

        public Builder me(RankItem r1) {
            this.f1042me = r1;
            return this;
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder rank_items(List<RankItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.rank_items = r1;
            return this;
        }

        public Builder remain_secs(Long r3) {
            this.remain_secs = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserRankPageRes> r0 = ProtoAdapter.newMessageAdapter(GetUserRankPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REMAIN_SECS = 0L;
    }

    public GetUserRankPageRes(Result r8, Page r9, Long r10, List<RankItem> r11, RankItem r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetUserRankPageRes(Result r2, Page r3, Long r4, List<RankItem> r5, RankItem r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.remain_secs = r4;
        this.rank_items = Internal.immutableCopyOf("rank_items", r5);
        this.f1041me = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserRankPageRes) == true) goto L8;
        return false;
    L8:
        GetUserRankPageRes r6 = (GetUserRankPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (Internal.equals(this.remain_secs, r6.remain_secs) == false) goto L21;
        if (this.rank_items.equals(r6.rank_items) == false) goto L21;
        if (Internal.equals(this.f1041me, r6.f1041me) == false) goto L21;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.remain_secs;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.rank_items.hashCode()) * 37;
        RankItem r12 = this.f1041me;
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
        r0.page = this.page;
        r0.remain_secs = this.remain_secs.longValue();
        r0.rank_items = Internal.copyOf(this.rank_items);
        r0.f1042me = this.f1041me;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
