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
public final class GetUserPopSubRankPageRes extends AndroidMessage<GetUserPopSubRankPageRes, Builder> {
    public static final ProtoAdapter<GetUserPopSubRankPageRes> ADAPTER = null;
    public static final Parcelable.Creator<GetUserPopSubRankPageRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    /* JADX INFO: renamed from: me, reason: collision with root package name */
    @WireField(adapter = "net.ihago.space.ktv.popularity.RankItem#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final RankItem f1039me;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "net.ihago.space.ktv.popularity.RankItem#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<RankItem> rank_items;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetUserPopSubRankPageRes, Builder> {

        /* JADX INFO: renamed from: me, reason: collision with root package name */
        public RankItem f1040me;
        public Page page;
        public List<RankItem> rank_items;
        public Result result;

        public Builder() {
            this.rank_items = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetUserPopSubRankPageRes build() {
            return new GetUserPopSubRankPageRes(this.result, this.page, this.rank_items, this.f1040me, super.buildUnknownFields());
        }

        public Builder me(RankItem r1) {
            this.f1040me = r1;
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

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetUserPopSubRankPageRes> r0 = ProtoAdapter.newMessageAdapter(GetUserPopSubRankPageRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetUserPopSubRankPageRes(Result r7, Page r8, List<RankItem> r9, RankItem r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetUserPopSubRankPageRes(Result r2, Page r3, List<RankItem> r4, RankItem r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.page = r3;
        this.rank_items = Internal.immutableCopyOf("rank_items", r4);
        this.f1039me = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetUserPopSubRankPageRes) == true) goto L8;
        return false;
    L8:
        GetUserPopSubRankPageRes r6 = (GetUserPopSubRankPageRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (Internal.equals(this.page, r6.page) == false) goto L19;
        if (this.rank_items.equals(r6.rank_items) == false) goto L19;
        if (Internal.equals(this.f1039me, r6.f1039me) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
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
        int r8 = (((r5 + r7) * 37) + this.rank_items.hashCode()) * 37;
        RankItem r9 = this.f1039me;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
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
        r0.rank_items = Internal.copyOf(this.rank_items);
        r0.f1040me = this.f1039me;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
