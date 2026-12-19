package net.ihago.rec.srv.home;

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
public final class GetGoldCoinWithGradeTypeRes extends AndroidMessage<GetGoldCoinWithGradeTypeRes, Builder> {
    public static final ProtoAdapter<GetGoldCoinWithGradeTypeRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGoldCoinWithGradeTypeRes> CREATOR = null;
    private static final long serialVersionUID = 0;

    @WireField(adapter = "net.ihago.rec.srv.home.GameItemStatic#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<GameItemStatic> GStatics;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.rec.srv.home.GoldCoinGrade#ADAPTER", label = WireField.Label.REPEATED, tag = 11)
    public final List<GoldCoinGrade> goldCoinGrades;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGoldCoinWithGradeTypeRes, Builder> {
        public List<GameItemStatic> GStatics;
        public List<GoldCoinGrade> goldCoinGrades;
        public Result result;

        public Builder() {
            this.GStatics = Internal.newMutableList();
            this.goldCoinGrades = Internal.newMutableList();
        }

        public Builder GStatics(List<GameItemStatic> r1) {
            Internal.checkElementsNotNull(r1);
            this.GStatics = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGoldCoinWithGradeTypeRes build() {
            return new GetGoldCoinWithGradeTypeRes(this.result, this.GStatics, this.goldCoinGrades, super.buildUnknownFields());
        }

        public Builder goldCoinGrades(List<GoldCoinGrade> r1) {
            Internal.checkElementsNotNull(r1);
            this.goldCoinGrades = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGoldCoinWithGradeTypeRes> r0 = ProtoAdapter.newMessageAdapter(GetGoldCoinWithGradeTypeRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetGoldCoinWithGradeTypeRes(Result r2, List<GameItemStatic> r3, List<GoldCoinGrade> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetGoldCoinWithGradeTypeRes(Result r2, List<GameItemStatic> r3, List<GoldCoinGrade> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.GStatics = Internal.immutableCopyOf("GStatics", r3);
        this.goldCoinGrades = Internal.immutableCopyOf("goldCoinGrades", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGoldCoinWithGradeTypeRes) == true) goto L8;
        return false;
    L8:
        GetGoldCoinWithGradeTypeRes r6 = (GetGoldCoinWithGradeTypeRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.GStatics.equals(r6.GStatics) == false) goto L17;
        if (this.goldCoinGrades.equals(r6.goldCoinGrades) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((((r1 + r3) * 37) + this.GStatics.hashCode()) * 37) + this.goldCoinGrades.hashCode();
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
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
        r0.GStatics = Internal.copyOf(this.GStatics);
        r0.goldCoinGrades = Internal.copyOf(this.goldCoinGrades);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
