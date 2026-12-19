package net.ihago.channel.srv.themeroom;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ThemeCntInfo extends AndroidMessage<ThemeCntInfo, Builder> {
    public static final ProtoAdapter<ThemeCntInfo> ADAPTER = null;
    public static final Parcelable.Creator<ThemeCntInfo> CREATOR = null;
    public static final Long DEFAULT_FIRSTEXPIREDUNIX = null;
    public static final Long DEFAULT_LEFT_COUNTS = null;
    public static final Integer DEFAULT_THEME_ID = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long FirstExpiredUnix;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long left_counts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer theme_id;

    public static final class Builder extends Message.Builder<ThemeCntInfo, Builder> {
        public long FirstExpiredUnix;
        public long left_counts;
        public int theme_id;

        public Builder() {
        }

        public Builder FirstExpiredUnix(Long r3) {
            this.FirstExpiredUnix = r3.longValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ThemeCntInfo build() {
            return new ThemeCntInfo(Integer.valueOf(this.theme_id), Long.valueOf(this.left_counts), Long.valueOf(this.FirstExpiredUnix), super.buildUnknownFields());
        }

        public Builder left_counts(Long r3) {
            this.left_counts = r3.longValue();
            return this;
        }

        public Builder theme_id(Integer r1) {
            this.theme_id = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ThemeCntInfo> r0 = ProtoAdapter.newMessageAdapter(ThemeCntInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_THEME_ID = 0;
        DEFAULT_LEFT_COUNTS = 0L;
        DEFAULT_FIRSTEXPIREDUNIX = 0L;
    }

    public ThemeCntInfo(Integer r2, Long r3, Long r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public ThemeCntInfo(Integer r2, Long r3, Long r4, ByteString r5) {
        super(ADAPTER, r5);
        this.theme_id = r2;
        this.left_counts = r3;
        this.FirstExpiredUnix = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ThemeCntInfo) == true) goto L8;
        return false;
    L8:
        ThemeCntInfo r6 = (ThemeCntInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.theme_id, r6.theme_id) == false) goto L17;
        if (Internal.equals(this.left_counts, r6.left_counts) == false) goto L17;
        if (Internal.equals(this.FirstExpiredUnix, r6.FirstExpiredUnix) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.theme_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.left_counts;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.FirstExpiredUnix;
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
        r0.theme_id = this.theme_id.intValue();
        r0.left_counts = this.left_counts.longValue();
        r0.FirstExpiredUnix = this.FirstExpiredUnix.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
