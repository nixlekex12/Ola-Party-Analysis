package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class ExtraUserData extends AndroidMessage<ExtraUserData, Builder> {
    public static final ProtoAdapter<ExtraUserData> ADAPTER = null;
    public static final Parcelable.Creator<ExtraUserData> CREATOR = null;
    public static final Boolean DEFAULT_IS_MUSICIAN = null;
    public static final Long DEFAULT_LIKE_COUNT = null;
    public static final Long DEFAULT_MUSIC_COUNT = null;
    public static final Boolean DEFAULT_ONLINE_STATUS = null;
    public static final Long DEFAULT_TOP_COMMENTS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean is_musician;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long like_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long music_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public final Boolean online_status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long top_comments;

    public static final class Builder extends Message.Builder<ExtraUserData, Builder> {
        public boolean is_musician;
        public long like_count;
        public long music_count;
        public boolean online_status;
        public long top_comments;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ExtraUserData build() {
            return new ExtraUserData(Boolean.valueOf(this.is_musician), Long.valueOf(this.music_count), Long.valueOf(this.like_count), Boolean.valueOf(this.online_status), Long.valueOf(this.top_comments), super.buildUnknownFields());
        }

        public Builder is_musician(Boolean r1) {
            this.is_musician = r1.booleanValue();
            return this;
        }

        public Builder like_count(Long r3) {
            this.like_count = r3.longValue();
            return this;
        }

        public Builder music_count(Long r3) {
            this.music_count = r3.longValue();
            return this;
        }

        public Builder online_status(Boolean r1) {
            this.online_status = r1.booleanValue();
            return this;
        }

        public Builder top_comments(Long r3) {
            this.top_comments = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ExtraUserData> r0 = ProtoAdapter.newMessageAdapter(ExtraUserData.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_MUSICIAN = r1;
        DEFAULT_MUSIC_COUNT = 0L;
        DEFAULT_LIKE_COUNT = 0L;
        DEFAULT_ONLINE_STATUS = r1;
        DEFAULT_TOP_COMMENTS = 0L;
    }

    public ExtraUserData(Boolean r8, Long r9, Long r10, Boolean r11, Long r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public ExtraUserData(Boolean r2, Long r3, Long r4, Boolean r5, Long r6, ByteString r7) {
        super(ADAPTER, r7);
        this.is_musician = r2;
        this.music_count = r3;
        this.like_count = r4;
        this.online_status = r5;
        this.top_comments = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ExtraUserData) == true) goto L8;
        return false;
    L8:
        ExtraUserData r6 = (ExtraUserData) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.is_musician, r6.is_musician) == false) goto L21;
        if (Internal.equals(this.music_count, r6.music_count) == false) goto L21;
        if (Internal.equals(this.like_count, r6.like_count) == false) goto L21;
        if (Internal.equals(this.online_status, r6.online_status) == false) goto L21;
        if (Internal.equals(this.top_comments, r6.top_comments) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Boolean r2 = this.is_musician;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.music_count;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.like_count;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Boolean r12 = this.online_status;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.top_comments;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.is_musician = this.is_musician.booleanValue();
        r0.music_count = this.music_count.longValue();
        r0.like_count = this.like_count.longValue();
        r0.online_status = this.online_status.booleanValue();
        r0.top_comments = this.top_comments.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
