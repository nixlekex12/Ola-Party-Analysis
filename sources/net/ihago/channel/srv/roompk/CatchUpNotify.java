package net.ihago.channel.srv.roompk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CatchUpNotify extends AndroidMessage<CatchUpNotify, Builder> {
    public static final ProtoAdapter<CatchUpNotify> ADAPTER = null;
    public static final Parcelable.Creator<CatchUpNotify> CREATOR = null;
    public static final String DEFAULT_CATCH_UP_ID = "";
    public static final String DEFAULT_CID = "";
    public static final Long DEFAULT_DANGER_SEAT = null;
    public static final Long DEFAULT_PERCENT = null;
    public static final Long DEFAULT_SECONDS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String catch_up_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long danger_seat;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long percent;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long seconds;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, String> tips;

    public static final class Builder extends Message.Builder<CatchUpNotify, Builder> {
        public String catch_up_id;
        public String cid;
        public long danger_seat;
        public long percent;
        public long seconds;
        public Map<String, String> tips;

        public Builder() {
            this.tips = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CatchUpNotify build() {
            return new CatchUpNotify(this.tips, Long.valueOf(this.seconds), Long.valueOf(this.percent), this.cid, Long.valueOf(this.danger_seat), this.catch_up_id, super.buildUnknownFields());
        }

        public Builder catch_up_id(String r1) {
            this.catch_up_id = r1;
            return this;
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder danger_seat(Long r3) {
            this.danger_seat = r3.longValue();
            return this;
        }

        public Builder percent(Long r3) {
            this.percent = r3.longValue();
            return this;
        }

        public Builder seconds(Long r3) {
            this.seconds = r3.longValue();
            return this;
        }

        public Builder tips(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.tips = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CatchUpNotify> r0 = ProtoAdapter.newMessageAdapter(CatchUpNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SECONDS = 0L;
        DEFAULT_PERCENT = 0L;
        DEFAULT_DANGER_SEAT = 0L;
    }

    public CatchUpNotify(Map<String, String> r9, Long r10, Long r11, String r12, Long r13, String r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public CatchUpNotify(Map<String, String> r2, Long r3, Long r4, String r5, Long r6, String r7, ByteString r8) {
        super(ADAPTER, r8);
        this.tips = Internal.immutableCopyOf("tips", r2);
        this.seconds = r3;
        this.percent = r4;
        this.cid = r5;
        this.danger_seat = r6;
        this.catch_up_id = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CatchUpNotify) == true) goto L8;
        return false;
    L8:
        CatchUpNotify r6 = (CatchUpNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (this.tips.equals(r6.tips) == false) goto L23;
        if (Internal.equals(this.seconds, r6.seconds) == false) goto L23;
        if (Internal.equals(this.percent, r6.percent) == false) goto L23;
        if (Internal.equals(this.cid, r6.cid) == false) goto L23;
        if (Internal.equals(this.danger_seat, r6.danger_seat) == false) goto L23;
        if (Internal.equals(this.catch_up_id, r6.catch_up_id) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = ((unknownFields().hashCode() * 37) + this.tips.hashCode()) * 37;
        Long r2 = this.seconds;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.percent;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.cid;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Long r12 = this.danger_seat;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.catch_up_id;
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
        r0.tips = Internal.copyOf(this.tips);
        r0.seconds = this.seconds.longValue();
        r0.percent = this.percent.longValue();
        r0.cid = this.cid;
        r0.danger_seat = this.danger_seat.longValue();
        r0.catch_up_id = this.catch_up_id;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
