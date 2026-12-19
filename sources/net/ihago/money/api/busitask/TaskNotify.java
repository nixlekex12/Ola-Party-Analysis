package net.ihago.money.api.busitask;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class TaskNotify extends AndroidMessage<TaskNotify, Builder> {
    public static final ProtoAdapter<TaskNotify> ADAPTER = null;
    public static final Parcelable.Creator<TaskNotify> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.busitask.BoxRewardNotify#ADAPTER", tag = 11)
    public final BoxRewardNotify box_reward;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.busitask.ProgressNotify#ADAPTER", tag = 10)
    public final ProgressNotify progress;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<TaskNotify, Builder> {
        public BoxRewardNotify box_reward;
        public Header header;
        public ProgressNotify progress;
        public int uri;

        public Builder() {
        }

        public Builder box_reward(BoxRewardNotify r1) {
            this.box_reward = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public TaskNotify build() {
            return new TaskNotify(this.header, Integer.valueOf(this.uri), this.progress, this.box_reward, super.buildUnknownFields());
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder progress(ProgressNotify r1) {
            this.progress = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<TaskNotify> r0 = ProtoAdapter.newMessageAdapter(TaskNotify.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public TaskNotify(Header r7, Integer r8, ProgressNotify r9, BoxRewardNotify r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public TaskNotify(Header r2, Integer r3, ProgressNotify r4, BoxRewardNotify r5, ByteString r6) {
        super(ADAPTER, r6);
        this.header = r2;
        this.uri = r3;
        this.progress = r4;
        this.box_reward = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof TaskNotify) == true) goto L8;
        return false;
    L8:
        TaskNotify r6 = (TaskNotify) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L19;
        if (Internal.equals(this.uri, r6.uri) == false) goto L19;
        if (Internal.equals(this.progress, r6.progress) == false) goto L19;
        if (Internal.equals(this.box_reward, r6.box_reward) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Header r2 = this.header;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Integer r6 = this.uri;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        ProgressNotify r9 = this.progress;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        BoxRewardNotify r12 = this.box_reward;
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
        r0.header = this.header;
        r0.uri = this.uri.intValue();
        r0.progress = this.progress;
        r0.box_reward = this.box_reward;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
