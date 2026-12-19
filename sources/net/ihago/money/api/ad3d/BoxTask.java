package net.ihago.money.api.ad3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.money.api.reward.Reward;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class BoxTask extends AndroidMessage<BoxTask, Builder> {
    public static final ProtoAdapter<BoxTask> ADAPTER = null;
    public static final Parcelable.Creator<BoxTask> CREATOR = null;
    public static final Long DEFAULT_STATUS = null;
    public static final Long DEFAULT_TASK_ID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.ad3d.Ad#ADAPTER", tag = 4)
    public final Ad ad;

    @WireField(adapter = "net.ihago.money.api.reward.Reward#ADAPTER", tag = 2)
    public final Reward reward;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long task_id;

    public static final class Builder extends Message.Builder<BoxTask, Builder> {
        public Ad ad;
        public Reward reward;
        public long status;
        public long task_id;

        public Builder() {
        }

        public Builder ad(Ad r1) {
            this.ad = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public BoxTask build() {
            return new BoxTask(Long.valueOf(this.task_id), this.reward, Long.valueOf(this.status), this.ad, super.buildUnknownFields());
        }

        public Builder reward(Reward r1) {
            this.reward = r1;
            return this;
        }

        public Builder status(Long r3) {
            this.status = r3.longValue();
            return this;
        }

        public Builder task_id(Long r3) {
            this.task_id = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<BoxTask> r0 = ProtoAdapter.newMessageAdapter(BoxTask.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TASK_ID = 0L;
        DEFAULT_STATUS = 0L;
    }

    public BoxTask(Long r7, Reward r8, Long r9, Ad r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public BoxTask(Long r2, Reward r3, Long r4, Ad r5, ByteString r6) {
        super(ADAPTER, r6);
        this.task_id = r2;
        this.reward = r3;
        this.status = r4;
        this.ad = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof BoxTask) == true) goto L8;
        return false;
    L8:
        BoxTask r6 = (BoxTask) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.task_id, r6.task_id) == false) goto L19;
        if (Internal.equals(this.reward, r6.reward) == false) goto L19;
        if (Internal.equals(this.status, r6.status) == false) goto L19;
        if (Internal.equals(this.ad, r6.ad) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.task_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Reward r6 = this.reward;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Long r9 = this.status;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        Ad r12 = this.ad;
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
        r0.task_id = this.task_id.longValue();
        r0.reward = this.reward;
        r0.status = this.status.longValue();
        r0.ad = this.ad;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
