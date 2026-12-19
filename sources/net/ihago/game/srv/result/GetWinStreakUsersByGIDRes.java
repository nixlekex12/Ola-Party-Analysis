package net.ihago.game.srv.result;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Page;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetWinStreakUsersByGIDRes extends AndroidMessage<GetWinStreakUsersByGIDRes, Builder> {
    public static final ProtoAdapter<GetWinStreakUsersByGIDRes> ADAPTER = null;
    public static final Parcelable.Creator<GetWinStreakUsersByGIDRes> CREATOR = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "common.Page#ADAPTER", tag = 2)
    public final Page page;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    @WireField(adapter = "net.ihago.game.srv.result.UserWinStreak#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<UserWinStreak> uidWinstreak;

    public static final class Builder extends Message.Builder<GetWinStreakUsersByGIDRes, Builder> {
        public Page page;
        public Result result;
        public List<UserWinStreak> uidWinstreak;

        public Builder() {
            this.uidWinstreak = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetWinStreakUsersByGIDRes build() {
            return new GetWinStreakUsersByGIDRes(this.result, this.page, this.uidWinstreak, super.buildUnknownFields());
        }

        public Builder page(Page r1) {
            this.page = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }

        public Builder uidWinstreak(List<UserWinStreak> r1) {
            Internal.checkElementsNotNull(r1);
            this.uidWinstreak = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetWinStreakUsersByGIDRes> r0 = ProtoAdapter.newMessageAdapter(GetWinStreakUsersByGIDRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetWinStreakUsersByGIDRes(Result r2, Page r3, List<UserWinStreak> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetWinStreakUsersByGIDRes(Result r2, Page r3, List<UserWinStreak> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.page = r3;
        this.uidWinstreak = Internal.immutableCopyOf("uidWinstreak", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetWinStreakUsersByGIDRes) == true) goto L8;
        return false;
    L8:
        GetWinStreakUsersByGIDRes r6 = (GetWinStreakUsersByGIDRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.page, r6.page) == false) goto L17;
        if (this.uidWinstreak.equals(r6.uidWinstreak) == false) goto L17;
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
        Page r6 = this.page;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.uidWinstreak.hashCode();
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
        r0.page = this.page;
        r0.uidWinstreak = Internal.copyOf(this.uidWinstreak);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
