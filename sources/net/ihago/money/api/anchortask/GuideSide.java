package net.ihago.money.api.anchortask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GuideSide extends AndroidMessage<GuideSide, Builder> {
    public static final ProtoAdapter<GuideSide> ADAPTER = null;
    public static final Parcelable.Creator<GuideSide> CREATOR = null;
    public static final Long DEFAULT_COUNT_DOWN = null;
    public static final String DEFAULT_ROOM_ID = "";
    public static final String DEFAULT_SVGA_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long count_down;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String room_Id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String svga_url;

    public static final class Builder extends Message.Builder<GuideSide, Builder> {
        public long count_down;
        public String room_Id;
        public String svga_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GuideSide build() {
            return new GuideSide(this.svga_url, Long.valueOf(this.count_down), this.room_Id, super.buildUnknownFields());
        }

        public Builder count_down(Long r3) {
            this.count_down = r3.longValue();
            return this;
        }

        public Builder room_Id(String r1) {
            this.room_Id = r1;
            return this;
        }

        public Builder svga_url(String r1) {
            this.svga_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GuideSide> r0 = ProtoAdapter.newMessageAdapter(GuideSide.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT_DOWN = 0L;
    }

    public GuideSide(String r2, Long r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GuideSide(String r2, Long r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.svga_url = r2;
        this.count_down = r3;
        this.room_Id = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GuideSide) == true) goto L8;
        return false;
    L8:
        GuideSide r6 = (GuideSide) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.svga_url, r6.svga_url) == false) goto L17;
        if (Internal.equals(this.count_down, r6.count_down) == false) goto L17;
        if (Internal.equals(this.room_Id, r6.room_Id) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.svga_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.count_down;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.room_Id;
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
        r0.svga_url = this.svga_url;
        r0.count_down = this.count_down.longValue();
        r0.room_Id = this.room_Id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
