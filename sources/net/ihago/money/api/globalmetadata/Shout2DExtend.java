package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Shout2DExtend extends AndroidMessage<Shout2DExtend, Builder> {
    public static final ProtoAdapter<Shout2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<Shout2DExtend> CREATOR = null;
    public static final Long DEFAULT_DAILY_LIMIT = null;
    public static final String DEFAULT_FONT_COLOR = "";
    public static final String DEFAULT_SKIN_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long daily_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String font_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String skin_url;

    public static final class Builder extends Message.Builder<Shout2DExtend, Builder> {
        public long daily_limit;
        public String font_color;
        public String skin_url;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Shout2DExtend build() {
            return new Shout2DExtend(Long.valueOf(this.daily_limit), this.skin_url, this.font_color, super.buildUnknownFields());
        }

        public Builder daily_limit(Long r3) {
            this.daily_limit = r3.longValue();
            return this;
        }

        public Builder font_color(String r1) {
            this.font_color = r1;
            return this;
        }

        public Builder skin_url(String r1) {
            this.skin_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Shout2DExtend> r0 = ProtoAdapter.newMessageAdapter(Shout2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_DAILY_LIMIT = 0L;
    }

    public Shout2DExtend(Long r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Shout2DExtend(Long r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.daily_limit = r2;
        this.skin_url = r3;
        this.font_color = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Shout2DExtend) == true) goto L8;
        return false;
    L8:
        Shout2DExtend r6 = (Shout2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.daily_limit, r6.daily_limit) == false) goto L17;
        if (Internal.equals(this.skin_url, r6.skin_url) == false) goto L17;
        if (Internal.equals(this.font_color, r6.font_color) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.daily_limit;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.skin_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.font_color;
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
        r0.daily_limit = this.daily_limit.longValue();
        r0.skin_url = this.skin_url;
        r0.font_color = this.font_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
