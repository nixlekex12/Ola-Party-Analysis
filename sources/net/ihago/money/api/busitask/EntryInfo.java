package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EntryInfo extends AndroidMessage<EntryInfo, Builder> {
    public static final ProtoAdapter<EntryInfo> ADAPTER = null;
    public static final Parcelable.Creator<EntryInfo> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.busitask.RocketInfo#ADAPTER", tag = 2)
    public final RocketInfo rocket_info;

    @WireField(adapter = "net.ihago.money.api.busitask.TaskInfo#ADAPTER", tag = 1)
    public final TaskInfo task_info;

    public static final class Builder extends Message.Builder<EntryInfo, Builder> {
        public RocketInfo rocket_info;
        public TaskInfo task_info;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EntryInfo build() {
            return new EntryInfo(this.task_info, this.rocket_info, super.buildUnknownFields());
        }

        public Builder rocket_info(RocketInfo r1) {
            this.rocket_info = r1;
            return this;
        }

        public Builder task_info(TaskInfo r1) {
            this.task_info = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<EntryInfo> r0 = ProtoAdapter.newMessageAdapter(EntryInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public EntryInfo(TaskInfo r2, RocketInfo r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public EntryInfo(TaskInfo r2, RocketInfo r3, ByteString r4) {
        super(ADAPTER, r4);
        this.task_info = r2;
        this.rocket_info = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EntryInfo) == true) goto L8;
        return false;
    L8:
        EntryInfo r6 = (EntryInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.task_info, r6.task_info) == false) goto L15;
        if (Internal.equals(this.rocket_info, r6.rocket_info) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        TaskInfo r2 = this.task_info;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        RocketInfo r6 = this.rocket_info;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.task_info = this.task_info;
        r0.rocket_info = this.rocket_info;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
