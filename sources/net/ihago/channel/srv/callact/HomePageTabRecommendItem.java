package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HomePageTabRecommendItem extends AndroidMessage<HomePageTabRecommendItem, Builder> {
    public static final ProtoAdapter<HomePageTabRecommendItem> ADAPTER = null;
    public static final Parcelable.Creator<HomePageTabRecommendItem> CREATOR = null;
    public static final Integer DEFAULT_ITEM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActDetail#ADAPTER", tag = 2)
    public final ActDetail act_detail;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomBanner#ADAPTER", tag = 3)
    public final RoomBanner banner;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer item_type;

    public static final class Builder extends Message.Builder<HomePageTabRecommendItem, Builder> {
        public ActDetail act_detail;
        public RoomBanner banner;
        public int item_type;

        public Builder() {
        }

        public Builder act_detail(ActDetail r1) {
            this.act_detail = r1;
            return this;
        }

        public Builder banner(RoomBanner r1) {
            this.banner = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HomePageTabRecommendItem build() {
            return new HomePageTabRecommendItem(Integer.valueOf(this.item_type), this.act_detail, this.banner, super.buildUnknownFields());
        }

        public Builder item_type(Integer r1) {
            this.item_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<HomePageTabRecommendItem> r0 = ProtoAdapter.newMessageAdapter(HomePageTabRecommendItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ITEM_TYPE = 0;
    }

    public HomePageTabRecommendItem(Integer r2, ActDetail r3, RoomBanner r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public HomePageTabRecommendItem(Integer r2, ActDetail r3, RoomBanner r4, ByteString r5) {
        super(ADAPTER, r5);
        this.item_type = r2;
        this.act_detail = r3;
        this.banner = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HomePageTabRecommendItem) == true) goto L8;
        return false;
    L8:
        HomePageTabRecommendItem r6 = (HomePageTabRecommendItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.item_type, r6.item_type) == false) goto L17;
        if (Internal.equals(this.act_detail, r6.act_detail) == false) goto L17;
        if (Internal.equals(this.banner, r6.banner) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.item_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        ActDetail r6 = this.act_detail;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        RoomBanner r9 = this.banner;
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
        r0.item_type = this.item_type.intValue();
        r0.act_detail = this.act_detail;
        r0.banner = this.banner;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
