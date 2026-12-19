package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import common.Header;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class FamilyPushMsg extends AndroidMessage<FamilyPushMsg, Builder> {
    public static final ProtoAdapter<FamilyPushMsg> ADAPTER = null;
    public static final Parcelable.Creator<FamilyPushMsg> CREATOR = null;
    public static final Integer DEFAULT_URI = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.family.FamilyCallNotify#ADAPTER", tag = 23)
    public final FamilyCallNotify callInfo;

    @WireField(adapter = "net.ihago.money.api.family.CoffersLuckyBagCanBeDivided#ADAPTER", tag = 14)
    public final CoffersLuckyBagCanBeDivided coffersLuckyBagCanBeDivided;

    @WireField(adapter = "net.ihago.money.api.family.CoffersLuckyBagCreate#ADAPTER", tag = 10)
    public final CoffersLuckyBagCreate coffersLuckyBagCreate;

    @WireField(adapter = "net.ihago.money.api.family.CoffersLuckyBagExhaust#ADAPTER", tag = 12)
    public final CoffersLuckyBagExhaust coffersLuckyBagExhaust;

    @WireField(adapter = "net.ihago.money.api.family.CoffersLuckyBagPrepare#ADAPTER", tag = 13)
    public final CoffersLuckyBagPrepare coffersLuckyBagPrepare;

    @WireField(adapter = "net.ihago.money.api.family.CoffersLuckyBagReduce#ADAPTER", tag = 11)
    public final CoffersLuckyBagReduce coffersLuckyBagReduce;

    @WireField(adapter = "net.ihago.money.api.family.CoffersTasksChange#ADAPTER", tag = 30)
    public final CoffersTasksChange coffersTaskChange;

    @WireField(adapter = "net.ihago.money.api.family.FamilyHighContributors#ADAPTER", tag = 21)
    public final FamilyHighContributors familyHighContributors;

    @WireField(adapter = "common.Header#ADAPTER", tag = 1)
    public final Header header;

    @WireField(adapter = "net.ihago.money.api.family.FamilyCallStart#ADAPTER", tag = 24)
    public final FamilyCallStart startInfo;

    @WireField(adapter = "net.ihago.money.api.family.FamilyUpgrade#ADAPTER", tag = Sdk$SDKMetric.SDKMetricType.AD_EXPIRED_BEFORE_PLAY_VALUE)
    public final FamilyUpgrade upgradeInfo;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer uri;

    public static final class Builder extends Message.Builder<FamilyPushMsg, Builder> {
        public FamilyCallNotify callInfo;
        public CoffersLuckyBagCanBeDivided coffersLuckyBagCanBeDivided;
        public CoffersLuckyBagCreate coffersLuckyBagCreate;
        public CoffersLuckyBagExhaust coffersLuckyBagExhaust;
        public CoffersLuckyBagPrepare coffersLuckyBagPrepare;
        public CoffersLuckyBagReduce coffersLuckyBagReduce;
        public CoffersTasksChange coffersTaskChange;
        public FamilyHighContributors familyHighContributors;
        public Header header;
        public FamilyCallStart startInfo;
        public FamilyUpgrade upgradeInfo;
        public int uri;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public FamilyPushMsg build() {
            return new FamilyPushMsg(this.header, Integer.valueOf(this.uri), this.coffersLuckyBagCreate, this.coffersLuckyBagReduce, this.coffersLuckyBagExhaust, this.coffersLuckyBagPrepare, this.coffersLuckyBagCanBeDivided, this.familyHighContributors, this.upgradeInfo, this.callInfo, this.startInfo, this.coffersTaskChange, super.buildUnknownFields());
        }

        public Builder callInfo(FamilyCallNotify r1) {
            this.callInfo = r1;
            return this;
        }

        public Builder coffersLuckyBagCanBeDivided(CoffersLuckyBagCanBeDivided r1) {
            this.coffersLuckyBagCanBeDivided = r1;
            return this;
        }

        public Builder coffersLuckyBagCreate(CoffersLuckyBagCreate r1) {
            this.coffersLuckyBagCreate = r1;
            return this;
        }

        public Builder coffersLuckyBagExhaust(CoffersLuckyBagExhaust r1) {
            this.coffersLuckyBagExhaust = r1;
            return this;
        }

        public Builder coffersLuckyBagPrepare(CoffersLuckyBagPrepare r1) {
            this.coffersLuckyBagPrepare = r1;
            return this;
        }

        public Builder coffersLuckyBagReduce(CoffersLuckyBagReduce r1) {
            this.coffersLuckyBagReduce = r1;
            return this;
        }

        public Builder coffersTaskChange(CoffersTasksChange r1) {
            this.coffersTaskChange = r1;
            return this;
        }

        public Builder familyHighContributors(FamilyHighContributors r1) {
            this.familyHighContributors = r1;
            return this;
        }

        public Builder header(Header r1) {
            this.header = r1;
            return this;
        }

        public Builder startInfo(FamilyCallStart r1) {
            this.startInfo = r1;
            return this;
        }

        public Builder upgradeInfo(FamilyUpgrade r1) {
            this.upgradeInfo = r1;
            return this;
        }

        public Builder uri(Integer r1) {
            this.uri = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<FamilyPushMsg> r0 = ProtoAdapter.newMessageAdapter(FamilyPushMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_URI = 0;
    }

    public FamilyPushMsg(Header r15, Integer r16, CoffersLuckyBagCreate r17, CoffersLuckyBagReduce r18, CoffersLuckyBagExhaust r19, CoffersLuckyBagPrepare r20, CoffersLuckyBagCanBeDivided r21, FamilyHighContributors r22, FamilyUpgrade r23, FamilyCallNotify r24, FamilyCallStart r25, CoffersTasksChange r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public FamilyPushMsg(Header r2, Integer r3, CoffersLuckyBagCreate r4, CoffersLuckyBagReduce r5, CoffersLuckyBagExhaust r6, CoffersLuckyBagPrepare r7, CoffersLuckyBagCanBeDivided r8, FamilyHighContributors r9, FamilyUpgrade r10, FamilyCallNotify r11, FamilyCallStart r12, CoffersTasksChange r13, ByteString r14) {
        super(ADAPTER, r14);
        this.header = r2;
        this.uri = r3;
        this.coffersLuckyBagCreate = r4;
        this.coffersLuckyBagReduce = r5;
        this.coffersLuckyBagExhaust = r6;
        this.coffersLuckyBagPrepare = r7;
        this.coffersLuckyBagCanBeDivided = r8;
        this.familyHighContributors = r9;
        this.upgradeInfo = r10;
        this.callInfo = r11;
        this.startInfo = r12;
        this.coffersTaskChange = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof FamilyPushMsg) == true) goto L8;
        return false;
    L8:
        FamilyPushMsg r6 = (FamilyPushMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.header, r6.header) == false) goto L35;
        if (Internal.equals(this.uri, r6.uri) == false) goto L35;
        if (Internal.equals(this.coffersLuckyBagCreate, r6.coffersLuckyBagCreate) == false) goto L35;
        if (Internal.equals(this.coffersLuckyBagReduce, r6.coffersLuckyBagReduce) == false) goto L35;
        if (Internal.equals(this.coffersLuckyBagExhaust, r6.coffersLuckyBagExhaust) == false) goto L35;
        if (Internal.equals(this.coffersLuckyBagPrepare, r6.coffersLuckyBagPrepare) == false) goto L35;
        if (Internal.equals(this.coffersLuckyBagCanBeDivided, r6.coffersLuckyBagCanBeDivided) == false) goto L35;
        if (Internal.equals(this.familyHighContributors, r6.familyHighContributors) == false) goto L35;
        if (Internal.equals(this.upgradeInfo, r6.upgradeInfo) == false) goto L35;
        if (Internal.equals(this.callInfo, r6.callInfo) == false) goto L35;
        if (Internal.equals(this.startInfo, r6.startInfo) == false) goto L35;
        if (Internal.equals(this.coffersTaskChange, r6.coffersTaskChange) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L53;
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
        CoffersLuckyBagCreate r9 = this.coffersLuckyBagCreate;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        CoffersLuckyBagReduce r12 = this.coffersLuckyBagReduce;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        CoffersLuckyBagExhaust r15 = this.coffersLuckyBagExhaust;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        CoffersLuckyBagPrepare r18 = this.coffersLuckyBagPrepare;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        CoffersLuckyBagCanBeDivided r21 = this.coffersLuckyBagCanBeDivided;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        FamilyHighContributors r24 = this.familyHighContributors;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        FamilyUpgrade r27 = this.upgradeInfo;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        FamilyCallNotify r30 = this.callInfo;
        if (r30 == null) goto L43;
        int r31 = r30.hashCode();
    L44:
        int r32 = (r29 + r31) * 37;
        FamilyCallStart r33 = this.startInfo;
        if (r33 == null) goto L47;
        int r34 = r33.hashCode();
    L48:
        int r35 = (r32 + r34) * 37;
        CoffersTasksChange r36 = this.coffersTaskChange;
        if (r36 == null) goto L51;
        r3 = r36.hashCode();
    L51:
        int r37 = r35 + r3;
        this.hashCode = r37;
        return r37;
    L47:
        r34 = 0;
        goto L48
    L43:
        r31 = 0;
        goto L44
    L39:
        r28 = 0;
        goto L40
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
    L53:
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
        r0.coffersLuckyBagCreate = this.coffersLuckyBagCreate;
        r0.coffersLuckyBagReduce = this.coffersLuckyBagReduce;
        r0.coffersLuckyBagExhaust = this.coffersLuckyBagExhaust;
        r0.coffersLuckyBagPrepare = this.coffersLuckyBagPrepare;
        r0.coffersLuckyBagCanBeDivided = this.coffersLuckyBagCanBeDivided;
        r0.familyHighContributors = this.familyHighContributors;
        r0.upgradeInfo = this.upgradeInfo;
        r0.callInfo = this.callInfo;
        r0.startInfo = this.startInfo;
        r0.coffersTaskChange = this.coffersTaskChange;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
