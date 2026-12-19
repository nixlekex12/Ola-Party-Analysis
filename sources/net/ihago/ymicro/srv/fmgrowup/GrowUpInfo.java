package net.ihago.ymicro.srv.fmgrowup;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GrowUpInfo extends AndroidMessage<GrowUpInfo, Builder> {
    public static final ProtoAdapter<GrowUpInfo> ADAPTER = null;
    public static final Parcelable.Creator<GrowUpInfo> CREATOR = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final String DEFAULT_MEDAL_ICON = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String medal_icon;

    public static final class Builder extends Message.Builder<GrowUpInfo, Builder> {
        public long level;
        public String medal_icon;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GrowUpInfo build() {
            return new GrowUpInfo(Long.valueOf(this.level), this.medal_icon, super.buildUnknownFields());
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder medal_icon(String r1) {
            this.medal_icon = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GrowUpInfo> r0 = ProtoAdapter.newMessageAdapter(GrowUpInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
    }

    public GrowUpInfo(Long r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GrowUpInfo(Long r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.level = r2;
        this.medal_icon = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GrowUpInfo) == true) goto L8;
        return false;
    L8:
        GrowUpInfo r6 = (GrowUpInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L15;
        if (Internal.equals(this.medal_icon, r6.medal_icon) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.medal_icon;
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
        r0.level = this.level.longValue();
        r0.medal_icon = this.medal_icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
