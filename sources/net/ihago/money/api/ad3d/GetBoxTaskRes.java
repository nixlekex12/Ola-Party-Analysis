package net.ihago.money.api.ad3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetBoxTaskRes extends AndroidMessage<GetBoxTaskRes, Builder> {
    public static final ProtoAdapter<GetBoxTaskRes> ADAPTER = null;
    public static final Parcelable.Creator<GetBoxTaskRes> CREATOR = null;
    public static final Long DEFAULT_COUNT_DOWN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.ad3d.BoxTask#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<BoxTask> box_tasks;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long count_down;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetBoxTaskRes, Builder> {
        public List<BoxTask> box_tasks;
        public long count_down;
        public Result result;

        public Builder() {
            this.box_tasks = Internal.newMutableList();
        }

        public Builder box_tasks(List<BoxTask> r1) {
            Internal.checkElementsNotNull(r1);
            this.box_tasks = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetBoxTaskRes build() {
            return new GetBoxTaskRes(this.result, Long.valueOf(this.count_down), this.box_tasks, super.buildUnknownFields());
        }

        public Builder count_down(Long r3) {
            this.count_down = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetBoxTaskRes> r0 = ProtoAdapter.newMessageAdapter(GetBoxTaskRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_COUNT_DOWN = 0L;
    }

    public GetBoxTaskRes(Result r2, Long r3, List<BoxTask> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetBoxTaskRes(Result r2, Long r3, List<BoxTask> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.count_down = r3;
        this.box_tasks = Internal.immutableCopyOf("box_tasks", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetBoxTaskRes) == true) goto L8;
        return false;
    L8:
        GetBoxTaskRes r6 = (GetBoxTaskRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.count_down, r6.count_down) == false) goto L17;
        if (this.box_tasks.equals(r6.box_tasks) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.count_down;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.box_tasks.hashCode();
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
        r0.result = this.result;
        r0.count_down = this.count_down.longValue();
        r0.box_tasks = Internal.copyOf(this.box_tasks);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
