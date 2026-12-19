package net.ihago.money.api.paylevel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ProtectBaseInfo extends AndroidMessage<ProtectBaseInfo, Builder> {
    public static final ProtoAdapter<ProtectBaseInfo> ADAPTER = null;
    public static final Parcelable.Creator<ProtectBaseInfo> CREATOR = null;
    public static final Long DEFAULT_DURATION_SECONDS = null;
    public static final Integer DEFAULT_LEVEL = null;
    public static final Long DEFAULT_TASK_EXP_LIMIT = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long duration_seconds;

    @WireField(adapter = "net.ihago.money.api.paylevel.PraiseInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<PraiseInfo> infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer level;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long task_exp_limit;

    public static final class Builder extends Message.Builder<ProtectBaseInfo, Builder> {
        public long duration_seconds;
        public List<PraiseInfo> infos;
        public int level;
        public long task_exp_limit;

        public Builder() {
            this.infos = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ProtectBaseInfo build() {
            return new ProtectBaseInfo(Integer.valueOf(this.level), Long.valueOf(this.duration_seconds), Long.valueOf(this.task_exp_limit), this.infos, super.buildUnknownFields());
        }

        public Builder duration_seconds(Long r3) {
            this.duration_seconds = r3.longValue();
            return this;
        }

        public Builder infos(List<PraiseInfo> r1) {
            Internal.checkElementsNotNull(r1);
            this.infos = r1;
            return this;
        }

        public Builder level(Integer r1) {
            this.level = r1.intValue();
            return this;
        }

        public Builder task_exp_limit(Long r3) {
            this.task_exp_limit = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ProtectBaseInfo> r0 = ProtoAdapter.newMessageAdapter(ProtectBaseInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LEVEL = 0;
        DEFAULT_DURATION_SECONDS = 0L;
        DEFAULT_TASK_EXP_LIMIT = 0L;
    }

    public ProtectBaseInfo(Integer r7, Long r8, Long r9, List<PraiseInfo> r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public ProtectBaseInfo(Integer r2, Long r3, Long r4, List<PraiseInfo> r5, ByteString r6) {
        super(ADAPTER, r6);
        this.level = r2;
        this.duration_seconds = r3;
        this.task_exp_limit = r4;
        this.infos = Internal.immutableCopyOf("infos", r5);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ProtectBaseInfo) == true) goto L8;
        return false;
    L8:
        ProtectBaseInfo r6 = (ProtectBaseInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.level, r6.level) == false) goto L19;
        if (Internal.equals(this.duration_seconds, r6.duration_seconds) == false) goto L19;
        if (Internal.equals(this.task_exp_limit, r6.task_exp_limit) == false) goto L19;
        if (this.infos.equals(r6.infos) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.level;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.duration_seconds;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.task_exp_limit;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.infos.hashCode();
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
        r0.level = this.level.intValue();
        r0.duration_seconds = this.duration_seconds.longValue();
        r0.task_exp_limit = this.task_exp_limit.longValue();
        r0.infos = Internal.copyOf(this.infos);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
