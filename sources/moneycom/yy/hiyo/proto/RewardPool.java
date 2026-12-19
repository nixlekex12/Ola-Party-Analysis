package moneycom.yy.hiyo.proto;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class RewardPool extends AndroidMessage<RewardPool, Builder> {
    public static final ProtoAdapter<RewardPool> ADAPTER = null;
    public static final Parcelable.Creator<RewardPool> CREATOR = null;
    public static final String DEFAULT_ACTIVITY_ID = "";
    public static final Integer DEFAULT_BACKUP_ID = null;
    public static final Integer DEFAULT_BACKUP_TYPE = null;
    public static final Long DEFAULT_CREATE_TIME = null;
    public static final String DEFAULT_DESCRIPTION = "";
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_OPERATOR = "";
    public static final String DEFAULT_POOL_NAME = "";
    public static final Long DEFAULT_UPDATE_TIME = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String activity_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer backup_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer backup_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String description;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String operator;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String pool_name;

    @WireField(adapter = "moneycom.yy.hiyo.proto.PrizeOrPackageInPool#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public final List<PrizeOrPackageInPool> prizes_or_packages_in_pool;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 12)
    public final Long update_time;

    public static final class Builder extends Message.Builder<RewardPool, Builder> {
        public String activity_id;
        public int backup_id;
        public int backup_type;
        public long create_time;
        public String description;
        public int id;
        public String operator;
        public String pool_name;
        public List<PrizeOrPackageInPool> prizes_or_packages_in_pool;
        public long update_time;

        public Builder() {
            this.prizes_or_packages_in_pool = Internal.newMutableList();
        }

        public Builder activity_id(String r1) {
            this.activity_id = r1;
            return this;
        }

        public Builder backup_id(Integer r1) {
            this.backup_id = r1.intValue();
            return this;
        }

        public Builder backup_type(Integer r1) {
            this.backup_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RewardPool build() {
            return new RewardPool(Integer.valueOf(this.id), this.activity_id, this.pool_name, Integer.valueOf(this.backup_type), Integer.valueOf(this.backup_id), this.prizes_or_packages_in_pool, this.description, this.operator, Long.valueOf(this.create_time), Long.valueOf(this.update_time), super.buildUnknownFields());
        }

        public Builder create_time(Long r3) {
            this.create_time = r3.longValue();
            return this;
        }

        public Builder description(String r1) {
            this.description = r1;
            return this;
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder operator(String r1) {
            this.operator = r1;
            return this;
        }

        public Builder pool_name(String r1) {
            this.pool_name = r1;
            return this;
        }

        public Builder prizes_or_packages_in_pool(List<PrizeOrPackageInPool> r1) {
            Internal.checkElementsNotNull(r1);
            this.prizes_or_packages_in_pool = r1;
            return this;
        }

        public Builder update_time(Long r3) {
            this.update_time = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<RewardPool> r0 = ProtoAdapter.newMessageAdapter(RewardPool.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_BACKUP_TYPE = 0;
        DEFAULT_BACKUP_ID = 0;
        DEFAULT_CREATE_TIME = 0L;
        DEFAULT_UPDATE_TIME = 0L;
    }

    public RewardPool(Integer r13, String r14, String r15, Integer r16, Integer r17, List<PrizeOrPackageInPool> r18, String r19, String r20, Long r21, Long r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public RewardPool(Integer r2, String r3, String r4, Integer r5, Integer r6, List<PrizeOrPackageInPool> r7, String r8, String r9, Long r10, Long r11, ByteString r12) {
        super(ADAPTER, r12);
        this.id = r2;
        this.activity_id = r3;
        this.pool_name = r4;
        this.backup_type = r5;
        this.backup_id = r6;
        this.prizes_or_packages_in_pool = Internal.immutableCopyOf("prizes_or_packages_in_pool", r7);
        this.description = r8;
        this.operator = r9;
        this.create_time = r10;
        this.update_time = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RewardPool) == true) goto L8;
        return false;
    L8:
        RewardPool r6 = (RewardPool) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L31;
        if (Internal.equals(this.activity_id, r6.activity_id) == false) goto L31;
        if (Internal.equals(this.pool_name, r6.pool_name) == false) goto L31;
        if (Internal.equals(this.backup_type, r6.backup_type) == false) goto L31;
        if (Internal.equals(this.backup_id, r6.backup_id) == false) goto L31;
        if (this.prizes_or_packages_in_pool.equals(r6.prizes_or_packages_in_pool) == false) goto L31;
        if (Internal.equals(this.description, r6.description) == false) goto L31;
        if (Internal.equals(this.operator, r6.operator) == false) goto L31;
        if (Internal.equals(this.create_time, r6.create_time) == false) goto L31;
        if (Internal.equals(this.update_time, r6.update_time) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L41;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.activity_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.pool_name;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Integer r12 = this.backup_type;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Integer r15 = this.backup_id;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this.prizes_or_packages_in_pool.hashCode()) * 37;
        String r18 = this.description;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.operator;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        Long r24 = this.create_time;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        Long r27 = this.update_time;
        if (r27 == null) goto L39;
        r3 = r27.hashCode();
    L39:
        int r28 = r26 + r3;
        this.hashCode = r28;
        return r28;
    L35:
        r25 = 0;
        goto L36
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
    L41:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.id = this.id.intValue();
        r0.activity_id = this.activity_id;
        r0.pool_name = this.pool_name;
        r0.backup_type = this.backup_type.intValue();
        r0.backup_id = this.backup_id.intValue();
        r0.prizes_or_packages_in_pool = Internal.copyOf(this.prizes_or_packages_in_pool);
        r0.description = this.description;
        r0.operator = this.operator;
        r0.create_time = this.create_time.longValue();
        r0.update_time = this.update_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
