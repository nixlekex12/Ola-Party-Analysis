package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import net.ihago.money.api.appconfigcenter.RoomBanner;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Banner extends AndroidMessage<Banner, Builder> {
    public static final ProtoAdapter<Banner> ADAPTER = null;
    public static final Parcelable.Creator<Banner> CREATOR = null;
    public static final Long DEFAULT_POS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long pos;

    @WireField(adapter = "net.ihago.money.api.appconfigcenter.RoomBanner#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<RoomBanner> room_banner;

    public static final class Builder extends Message.Builder<Banner, Builder> {
        public long pos;
        public List<RoomBanner> room_banner;

        public Builder() {
            this.room_banner = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Banner build() {
            return new Banner(this.room_banner, Long.valueOf(this.pos), super.buildUnknownFields());
        }

        public Builder pos(Long r3) {
            this.pos = r3.longValue();
            return this;
        }

        public Builder room_banner(List<RoomBanner> r1) {
            Internal.checkElementsNotNull(r1);
            this.room_banner = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Banner> r0 = ProtoAdapter.newMessageAdapter(Banner.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_POS = 0L;
    }

    public Banner(List<RoomBanner> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public Banner(List<RoomBanner> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.room_banner = Internal.immutableCopyOf("room_banner", r2);
        this.pos = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Banner) == true) goto L8;
        return false;
    L8:
        Banner r6 = (Banner) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.room_banner.equals(r6.room_banner) == false) goto L15;
        if (Internal.equals(this.pos, r6.pos) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.room_banner.hashCode()) * 37;
        Long r2 = this.pos;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.room_banner = Internal.copyOf(this.room_banner);
        r0.pos = this.pos.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
