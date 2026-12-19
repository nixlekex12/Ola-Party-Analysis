package net.ihago.money.api.globalmetadata;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class HeadIcon2DExtend extends AndroidMessage<HeadIcon2DExtend, Builder> {
    public static final ProtoAdapter<HeadIcon2DExtend> ADAPTER = null;
    public static final Parcelable.Creator<HeadIcon2DExtend> CREATOR = null;
    public static final Long DEFAULT_ACTIVITY_ID = null;
    public static final Long DEFAULT_LEVEL = null;
    public static final Boolean DEFAULT_ONLY_BBS = null;
    public static final String DEFAULT_URL_H5 = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long activity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean only_bbs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String url_h5;

    public static final class Builder extends Message.Builder<HeadIcon2DExtend, Builder> {
        public long activity_id;
        public long level;
        public boolean only_bbs;
        public String url_h5;

        public Builder() {
        }

        public Builder activity_id(Long r3) {
            this.activity_id = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public HeadIcon2DExtend build() {
            return new HeadIcon2DExtend(Long.valueOf(this.level), Boolean.valueOf(this.only_bbs), Long.valueOf(this.activity_id), this.url_h5, super.buildUnknownFields());
        }

        public Builder level(Long r3) {
            this.level = r3.longValue();
            return this;
        }

        public Builder only_bbs(Boolean r1) {
            this.only_bbs = r1.booleanValue();
            return this;
        }

        public Builder url_h5(String r1) {
            this.url_h5 = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<HeadIcon2DExtend> r0 = ProtoAdapter.newMessageAdapter(HeadIcon2DExtend.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0L;
        DEFAULT_ONLY_BBS = Boolean.FALSE;
        DEFAULT_ACTIVITY_ID = 0L;
    }

    public HeadIcon2DExtend(Long r7, Boolean r8, Long r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public HeadIcon2DExtend(Long r2, Boolean r3, Long r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.level = r2;
        this.only_bbs = r3;
        this.activity_id = r4;
        this.url_h5 = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof HeadIcon2DExtend) == true) goto L8;
        return false;
    L8:
        HeadIcon2DExtend r6 = (HeadIcon2DExtend) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L19;
        if (Internal.equals(this.only_bbs, r6.only_bbs) == false) goto L19;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L19;
        if (Internal.equals(this.url_h5, r6.url_h5) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.only_bbs;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.activity_id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.url_h5;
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
        r0.level = this.level.longValue();
        r0.only_bbs = this.only_bbs.booleanValue();
        r0.activity_id = this.activity_id.longValue();
        r0.url_h5 = this.url_h5;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
