package net.ihago.omega.api.gamelead;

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
public final class GetGameConfigRes extends AndroidMessage<GetGameConfigRes, Builder> {
    public static final ProtoAdapter<GetGameConfigRes> ADAPTER = null;
    public static final Parcelable.Creator<GetGameConfigRes> CREATOR = null;
    public static final Integer DEFAULT_ONE_GAME_WIN = null;
    public static final Integer DEFAULT_OTHER_GAME_WIN = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> one_game_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer one_game_win;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public final Integer other_game_win;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetGameConfigRes, Builder> {
        public List<String> one_game_ids;
        public int one_game_win;
        public int other_game_win;
        public Result result;

        public Builder() {
            this.one_game_ids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetGameConfigRes build() {
            return new GetGameConfigRes(this.result, this.one_game_ids, Integer.valueOf(this.one_game_win), Integer.valueOf(this.other_game_win), super.buildUnknownFields());
        }

        public Builder one_game_ids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.one_game_ids = r1;
            return this;
        }

        public Builder one_game_win(Integer r1) {
            this.one_game_win = r1.intValue();
            return this;
        }

        public Builder other_game_win(Integer r1) {
            this.other_game_win = r1.intValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetGameConfigRes> r0 = ProtoAdapter.newMessageAdapter(GetGameConfigRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ONE_GAME_WIN = 0;
        DEFAULT_OTHER_GAME_WIN = 0;
    }

    public GetGameConfigRes(Result r7, List<String> r8, Integer r9, Integer r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetGameConfigRes(Result r2, List<String> r3, Integer r4, Integer r5, ByteString r6) {
        super(ADAPTER, r6);
        this.result = r2;
        this.one_game_ids = Internal.immutableCopyOf("one_game_ids", r3);
        this.one_game_win = r4;
        this.other_game_win = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetGameConfigRes) == true) goto L8;
        return false;
    L8:
        GetGameConfigRes r6 = (GetGameConfigRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L19;
        if (this.one_game_ids.equals(r6.one_game_ids) == false) goto L19;
        if (Internal.equals(this.one_game_win, r6.one_game_win) == false) goto L19;
        if (Internal.equals(this.other_game_win, r6.other_game_win) == false) goto L19;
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
        int r5 = (((r1 + r4) * 37) + this.one_game_ids.hashCode()) * 37;
        Integer r6 = this.one_game_win;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.other_game_win;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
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
        r0.one_game_ids = Internal.copyOf(this.one_game_ids);
        r0.one_game_win = this.one_game_win.intValue();
        r0.other_game_win = this.other_game_win.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
