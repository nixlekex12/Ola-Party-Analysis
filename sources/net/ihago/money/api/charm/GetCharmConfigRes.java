package net.ihago.money.api.charm;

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
public final class GetCharmConfigRes extends AndroidMessage<GetCharmConfigRes, Builder> {
    public static final ProtoAdapter<GetCharmConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetCharmConfigRes> CREATOR = null;
    public static final Long DEFAULT_CHARM_TOP = null;
    public static final Long DEFAULT_CONTRIBUTION_TOP = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.charm.AwardItem#ADAPTER", label = WireField.Label.REPEATED, tag = 12)
    public final List<AwardItem> charm_awards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long charm_top;

    @WireField(adapter = "net.ihago.money.api.charm.AwardItem#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public final List<AwardItem> contribution_awards;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public final Long contribution_top;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetCharmConfigRes, Builder> {
        public List<AwardItem> charm_awards;
        public long charm_top;
        public List<AwardItem> contribution_awards;
        public long contribution_top;
        public Result result;

        public Builder() {
            this.charm_awards = Internal.newMutableList();
            this.contribution_awards = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetCharmConfigRes build() {
            return new GetCharmConfigRes(this.result, Long.valueOf(this.charm_top), this.charm_awards, Long.valueOf(this.contribution_top), this.contribution_awards, super.buildUnknownFields());
        }

        public Builder charm_awards(List<AwardItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.charm_awards = r1;
            return this;
        }

        public Builder charm_top(Long r3) {
            this.charm_top = r3.longValue();
            return this;
        }

        public Builder contribution_awards(List<AwardItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.contribution_awards = r1;
            return this;
        }

        public Builder contribution_top(Long r3) {
            this.contribution_top = r3.longValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetCharmConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetCharmConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_CHARM_TOP = 0L;
        DEFAULT_CONTRIBUTION_TOP = 0L;
    }

    public GetCharmConfigRes(Result r8, Long r9, List<AwardItem> r10, Long r11, List<AwardItem> r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public GetCharmConfigRes(Result r2, Long r3, List<AwardItem> r4, Long r5, List<AwardItem> r6, ByteString r7) {
        super(ADAPTER, r7);
        this.result = r2;
        this.charm_top = r3;
        this.charm_awards = Internal.immutableCopyOf("charm_awards", r4);
        this.contribution_top = r5;
        this.contribution_awards = Internal.immutableCopyOf("contribution_awards", r6);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetCharmConfigRes) == true) goto L8;
        return false;
    L8:
        GetCharmConfigRes r6 = (GetCharmConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L21;
        if (Internal.equals(this.charm_top, r6.charm_top) == false) goto L21;
        if (this.charm_awards.equals(r6.charm_awards) == false) goto L21;
        if (Internal.equals(this.contribution_top, r6.contribution_top) == false) goto L21;
        if (this.contribution_awards.equals(r6.contribution_awards) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.charm_top;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (((r5 + r7) * 37) + this.charm_awards.hashCode()) * 37;
        Long r9 = this.contribution_top;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = ((r8 + r3) * 37) + this.contribution_awards.hashCode();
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
        r0.result = this.result;
        r0.charm_top = this.charm_top.longValue();
        r0.charm_awards = Internal.copyOf(this.charm_awards);
        r0.contribution_top = this.contribution_top.longValue();
        r0.contribution_awards = Internal.copyOf(this.contribution_awards);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
