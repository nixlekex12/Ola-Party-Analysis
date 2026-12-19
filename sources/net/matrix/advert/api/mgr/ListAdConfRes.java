package net.matrix.advert.api.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ListAdConfRes extends AndroidMessage<ListAdConfRes, Builder> {
    public static final ProtoAdapter<ListAdConfRes> ADAPTER = null;
    public static final Parcelable.Creator<ListAdConfRes> CREATOR = null;
    public static final Long DEFAULT_AD_FREE_EXPIRED_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long ad_free_expired_time;

    @WireField(adapter = "net.matrix.advert.api.mgr.AdLocationInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<AdLocationInfo> ads;

    @WireField(adapter = "common.Page#ADAPTER", tag = 10)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.matrix.advert.api.mgr.AdSceneInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<AdSceneInfo> scenes;

    public static final class Builder extends Message.Builder<ListAdConfRes, Builder> {
        public long ad_free_expired_time;
        public List<AdLocationInfo> ads;
        public Page page;
        public Result result;
        public List<AdSceneInfo> scenes;

        public Builder() {
            this.ads = Internal.newMutableList();
            this.scenes = Internal.newMutableList();
        }

        public Builder ad_free_expired_time(Long r3) {
            this.ad_free_expired_time = r3.longValue();
            return this;
        }

        public Builder ads(List<AdLocationInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.ads = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ListAdConfRes build() {
            return new ListAdConfRes(this.result, this.page, this.ads, this.scenes, Long.valueOf(this.ad_free_expired_time), super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder scenes(List<AdSceneInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.scenes = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ListAdConfRes> r0 = ProtoAdapter.newMessageAdapter(ListAdConfRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_AD_FREE_EXPIRED_TIME = 0L;
    }

    public ListAdConfRes(Result r8, Page r9, List<AdLocationInfo> r10, List<AdSceneInfo> r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ListAdConfRes(Result r2, Page r3, List<AdLocationInfo> r4, List<AdSceneInfo> r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.page = r3;
        this.ads = Internal.immutableCopyOf("ads", r4);
        this.scenes = Internal.immutableCopyOf("scenes", r5);
        this.ad_free_expired_time = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ListAdConfRes) == true) goto L8;
        return false;
    L8:
        ListAdConfRes r6 = (ListAdConfRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.page, r6.page) == false) goto L21;
        if (this.ads.equals(r6.ads) == false) goto L21;
        if (this.scenes.equals(r6.scenes) == false) goto L21;
        if (Internal.equals(this.ad_free_expired_time, r6.ad_free_expired_time) == false) goto L21;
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
        int r8 = (((((r5 + r7) * 37) + this.ads.hashCode()) * 37) + this.scenes.hashCode()) * 37;
        Long r9 = this.ad_free_expired_time;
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
        r0.ads = Internal.copyOf(this.ads);
        r0.scenes = Internal.copyOf(this.scenes);
        r0.ad_free_expired_time = this.ad_free_expired_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
