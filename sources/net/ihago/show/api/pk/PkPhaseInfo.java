package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class PkPhaseInfo extends AndroidMessage<PkPhaseInfo, Builder> {
    public static final ProtoAdapter<PkPhaseInfo> ADAPTER = null;
    public static final Parcelable.Creator<PkPhaseInfo> CREATOR = null;
    public static final Long DEFAULT_COUNT_DOWN = null;
    public static final Integer DEFAULT_PHASE = null;
    public static final Long DEFAULT_PKING_FINISH_TIMESTAMP = null;
    public static final String DEFAULT_PK_ID = "";
    public static final String DEFAULT_PUNISH = "";
    public static final Long DEFAULT_START_TIMESTAMP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long count_down;

    @WireField(adapter = "net.ihago.show.api.pk.PkInfo#ADAPTER", tag = 6)
    public final PkInfo other_pk_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer phase;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String pk_id;

    @WireField(adapter = "net.ihago.show.api.pk.PkInfo#ADAPTER", tag = 5)
    public final PkInfo pk_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public final Long pking_finish_timestamp;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String punish;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long start_timestamp;

    public static final class Builder extends Message.Builder<PkPhaseInfo, Builder> {
        public long count_down;
        public PkInfo other_pk_info;
        public int phase;
        public String pk_id;
        public PkInfo pk_info;
        public long pking_finish_timestamp;
        public String punish;
        public long start_timestamp;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public PkPhaseInfo build() {
            return new PkPhaseInfo(this.pk_id, Integer.valueOf(this.phase), Long.valueOf(this.count_down), this.pk_info, this.other_pk_info, this.punish, Long.valueOf(this.start_timestamp), Long.valueOf(this.pking_finish_timestamp), super.buildUnknownFields());
        }

        public Builder count_down(Long r3) {
            this.count_down = r3.longValue();
            return this;
        }

        public Builder other_pk_info(PkInfo r1) {
            this.other_pk_info = r1;
            return this;
        }

        public Builder phase(Integer r1) {
            this.phase = r1.intValue();
            return this;
        }

        public Builder pk_id(String r1) {
            this.pk_id = r1;
            return this;
        }

        public Builder pk_info(PkInfo r1) {
            this.pk_info = r1;
            return this;
        }

        public Builder pking_finish_timestamp(Long r3) {
            this.pking_finish_timestamp = r3.longValue();
            return this;
        }

        public Builder punish(String r1) {
            this.punish = r1;
            return this;
        }

        public Builder start_timestamp(Long r3) {
            this.start_timestamp = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<PkPhaseInfo> r0 = ProtoAdapter.newMessageAdapter(PkPhaseInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PHASE = 0;
        DEFAULT_COUNT_DOWN = 0L;
        DEFAULT_START_TIMESTAMP = 0L;
        DEFAULT_PKING_FINISH_TIMESTAMP = 0L;
    }

    public PkPhaseInfo(String r11, Integer r12, Long r13, PkInfo r14, PkInfo r15, String r16, Long r17, Long r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public PkPhaseInfo(String r2, Integer r3, Long r4, PkInfo r5, PkInfo r6, String r7, Long r8, Long r9, ByteString r10) {
        super(ADAPTER, r10);
        this.pk_id = r2;
        this.phase = r3;
        this.count_down = r4;
        this.pk_info = r5;
        this.other_pk_info = r6;
        this.punish = r7;
        this.start_timestamp = r8;
        this.pking_finish_timestamp = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof PkPhaseInfo) == true) goto L8;
        return false;
    L8:
        PkPhaseInfo r6 = (PkPhaseInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.pk_id, r6.pk_id) == false) goto L27;
        if (Internal.equals(this.phase, r6.phase) == false) goto L27;
        if (Internal.equals(this.count_down, r6.count_down) == false) goto L27;
        if (Internal.equals(this.pk_info, r6.pk_info) == false) goto L27;
        if (Internal.equals(this.other_pk_info, r6.other_pk_info) == false) goto L27;
        if (Internal.equals(this.punish, r6.punish) == false) goto L27;
        if (Internal.equals(this.start_timestamp, r6.start_timestamp) == false) goto L27;
        if (Internal.equals(this.pking_finish_timestamp, r6.pking_finish_timestamp) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.pk_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.phase;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.count_down;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        PkInfo r12 = this.pk_info;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        PkInfo r15 = this.other_pk_info;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.punish;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Long r21 = this.start_timestamp;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.pking_finish_timestamp;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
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
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.pk_id = this.pk_id;
        r0.phase = this.phase.intValue();
        r0.count_down = this.count_down.longValue();
        r0.pk_info = this.pk_info;
        r0.other_pk_info = this.other_pk_info;
        r0.punish = this.punish;
        r0.start_timestamp = this.start_timestamp.longValue();
        r0.pking_finish_timestamp = this.pking_finish_timestamp.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
