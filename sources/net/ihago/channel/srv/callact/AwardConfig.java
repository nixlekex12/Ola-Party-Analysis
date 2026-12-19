package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AwardConfig extends AndroidMessage<AwardConfig, Builder> {
    public static final ProtoAdapter<AwardConfig> ADAPTER = null;
    public static final Parcelable.Creator<AwardConfig> CREATOR = null;
    public static final Boolean DEFAULT_MASTER_JOIN = null;
    public static final Integer DEFAULT_RANK_TYPE = null;
    public static final Long DEFAULT_RECEIVE_WAIT_HOUR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.AwardGrade#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<AwardGrade> grades;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean master_join;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer rank_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long receive_wait_hour;

    public static final class Builder extends Message.Builder<AwardConfig, Builder> {
        public List<AwardGrade> grades;
        public boolean master_join;
        public int rank_type;
        public long receive_wait_hour;

        public Builder() {
            this.grades = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AwardConfig build() {
            return new AwardConfig(Integer.valueOf(this.rank_type), Boolean.valueOf(this.master_join), this.grades, Long.valueOf(this.receive_wait_hour), super.buildUnknownFields());
        }

        public Builder grades(List<AwardGrade> r1) {
            Internal.checkElementsNotNull(r1);
            this.grades = r1;
            return this;
        }

        public Builder master_join(Boolean r1) {
            this.master_join = r1.booleanValue();
            return this;
        }

        public Builder rank_type(Integer r1) {
            this.rank_type = r1.intValue();
            return this;
        }

        public Builder receive_wait_hour(Long r3) {
            this.receive_wait_hour = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AwardConfig> r0 = ProtoAdapter.newMessageAdapter(AwardConfig.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RANK_TYPE = 0;
        DEFAULT_MASTER_JOIN = Boolean.FALSE;
        DEFAULT_RECEIVE_WAIT_HOUR = 0L;
    }

    public AwardConfig(Integer r7, Boolean r8, List<AwardGrade> r9, Long r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public AwardConfig(Integer r2, Boolean r3, List<AwardGrade> r4, Long r5, ByteString r6) {
        super(ADAPTER, r6);
        this.rank_type = r2;
        this.master_join = r3;
        this.grades = Internal.immutableCopyOf("grades", r4);
        this.receive_wait_hour = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AwardConfig) == true) goto L8;
        return false;
    L8:
        AwardConfig r6 = (AwardConfig) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.rank_type, r6.rank_type) == false) goto L19;
        if (Internal.equals(this.master_join, r6.master_join) == false) goto L19;
        if (this.grades.equals(r6.grades) == false) goto L19;
        if (Internal.equals(this.receive_wait_hour, r6.receive_wait_hour) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.rank_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.master_join;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.grades.hashCode()) * 37;
        Long r9 = this.receive_wait_hour;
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
        r0.rank_type = this.rank_type.intValue();
        r0.master_join = this.master_join.booleanValue();
        r0.grades = Internal.copyOf(this.grades);
        r0.receive_wait_hour = this.receive_wait_hour.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
