package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class NotifyInfo extends AndroidMessage<NotifyInfo, Builder> {
    public static final ProtoAdapter<NotifyInfo> ADAPTER = null;
    public static final Parcelable.Creator<NotifyInfo> CREATOR = null;
    public static final String DEFAULT_CONTENT = "";
    public static final Long DEFAULT_END_TS = null;
    public static final String DEFAULT_GAME_ID = "";
    public static final Boolean DEFAULT_ONCE_PER_DAY = null;
    public static final Long DEFAULT_START_TS = null;
    public static final String DEFAULT_TITLE = "";
    public static final Integer DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long end_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String game_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean once_per_day;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long start_ts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer type;

    public static final class Builder extends Message.Builder<NotifyInfo, Builder> {
        public String content;
        public long end_ts;
        public String game_id;
        public boolean once_per_day;
        public long start_ts;
        public String title;
        public int type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public NotifyInfo build() {
            return new NotifyInfo(Integer.valueOf(this.type), Boolean.valueOf(this.once_per_day), this.title, this.content, this.game_id, Long.valueOf(this.start_ts), Long.valueOf(this.end_ts), super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder end_ts(Long r3) {
            this.end_ts = r3.longValue();
            return this;
        }

        public Builder game_id(String r1) {
            this.game_id = r1;
            return this;
        }

        public Builder once_per_day(Boolean r1) {
            this.once_per_day = r1.booleanValue();
            return this;
        }

        public Builder start_ts(Long r3) {
            this.start_ts = r3.longValue();
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }

        public Builder type(Integer r1) {
            this.type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<NotifyInfo> r0 = ProtoAdapter.newMessageAdapter(NotifyInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0;
        DEFAULT_ONCE_PER_DAY = Boolean.FALSE;
        DEFAULT_START_TS = 0L;
        DEFAULT_END_TS = 0L;
    }

    public NotifyInfo(Integer r10, Boolean r11, String r12, String r13, String r14, Long r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public NotifyInfo(Integer r2, Boolean r3, String r4, String r5, String r6, Long r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.type = r2;
        this.once_per_day = r3;
        this.title = r4;
        this.content = r5;
        this.game_id = r6;
        this.start_ts = r7;
        this.end_ts = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof NotifyInfo) == true) goto L8;
        return false;
    L8:
        NotifyInfo r6 = (NotifyInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(this.once_per_day, r6.once_per_day) == false) goto L25;
        if (Internal.equals(this.title, r6.title) == false) goto L25;
        if (Internal.equals(this.content, r6.content) == false) goto L25;
        if (Internal.equals(this.game_id, r6.game_id) == false) goto L25;
        if (Internal.equals(this.start_ts, r6.start_ts) == false) goto L25;
        if (Internal.equals(this.end_ts, r6.end_ts) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.once_per_day;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.content;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.game_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.start_ts;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.end_ts;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.type = this.type.intValue();
        r0.once_per_day = this.once_per_day.booleanValue();
        r0.title = this.title;
        r0.content = this.content;
        r0.game_id = this.game_id;
        r0.start_ts = this.start_ts.longValue();
        r0.end_ts = this.end_ts.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
