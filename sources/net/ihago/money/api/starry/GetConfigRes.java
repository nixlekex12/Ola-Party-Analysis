package net.ihago.money.api.starry;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetConfigRes extends AndroidMessage<GetConfigRes, Builder> {
    public static final ProtoAdapter<GetConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetConfigRes> CREATOR = null;
    public static final Boolean DEFAULT_OPEN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.starry.StarryLevelConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 13)
    public final List<StarryLevelConfig> levels;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean open;

    @WireField(adapter = "net.ihago.money.api.starry.NobleStarryValue#ADAPTER", label = WireField.Label.REPEATED, tag = 21)
    public final List<NobleStarryValue> open_noble;

    @WireField(adapter = "net.ihago.money.api.starry.NobleStarryValue#ADAPTER", label = WireField.Label.REPEATED, tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final List<NobleStarryValue> renew_noble;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.money.api.starry.TaskConfig#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<TaskConfig> tasks;

    public static final class Builder extends Message.Builder<GetConfigRes, Builder> {
        public List<StarryLevelConfig> levels;
        public boolean open;
        public List<NobleStarryValue> open_noble;
        public List<NobleStarryValue> renew_noble;
        public Result result;
        public List<TaskConfig> tasks;

        public Builder() {
            this.tasks = Internal.newMutableList();
            this.levels = Internal.newMutableList();
            this.open_noble = Internal.newMutableList();
            this.renew_noble = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetConfigRes build() {
            return new GetConfigRes(this.result, Boolean.valueOf(this.open), this.tasks, this.levels, this.open_noble, this.renew_noble, super.buildUnknownFields());
        }

        public Builder levels(List<StarryLevelConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.levels = r1;
            return this;
        }

        public Builder open(Boolean r1) {
            this.open = r1.booleanValue();
            return this;
        }

        public Builder open_noble(List<NobleStarryValue> r1) {
            Internal.checkElementsNotNull(r1);
            this.open_noble = r1;
            return this;
        }

        public Builder renew_noble(List<NobleStarryValue> r1) {
            Internal.checkElementsNotNull(r1);
            this.renew_noble = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder tasks(List<TaskConfig> r1) {
            Internal.checkElementsNotNull(r1);
            this.tasks = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_OPEN = Boolean.FALSE;
    }

    public GetConfigRes(Result r9, Boolean r10, List<TaskConfig> r11, List<StarryLevelConfig> r12, List<NobleStarryValue> r13, List<NobleStarryValue> r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public GetConfigRes(Result r2, Boolean r3, List<TaskConfig> r4, List<StarryLevelConfig> r5, List<NobleStarryValue> r6, List<NobleStarryValue> r7, ByteString r8) {
        super(ADAPTER, r8);
        this.result = r2;
        this.open = r3;
        this.tasks = Internal.immutableCopyOf("tasks", r4);
        this.levels = Internal.immutableCopyOf("levels", r5);
        this.open_noble = Internal.immutableCopyOf("open_noble", r6);
        this.renew_noble = Internal.immutableCopyOf("renew_noble", r7);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetConfigRes) == true) goto L8;
        return false;
    L8:
        GetConfigRes r6 = (GetConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L23;
        if (Internal.equals(this.open, r6.open) == false) goto L23;
        if (this.tasks.equals(r6.tasks) == false) goto L23;
        if (this.levels.equals(r6.levels) == false) goto L23;
        if (this.open_noble.equals(r6.open_noble) == false) goto L23;
        if (this.renew_noble.equals(r6.renew_noble) == false) goto L23;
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
        Boolean r6 = this.open;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((((((((r5 + r3) * 37) + this.tasks.hashCode()) * 37) + this.levels.hashCode()) * 37) + this.open_noble.hashCode()) * 37) + this.renew_noble.hashCode();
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
        r0.open = this.open.booleanValue();
        r0.tasks = Internal.copyOf(this.tasks);
        r0.levels = Internal.copyOf(this.levels);
        r0.open_noble = Internal.copyOf(this.open_noble);
        r0.renew_noble = Internal.copyOf(this.renew_noble);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
