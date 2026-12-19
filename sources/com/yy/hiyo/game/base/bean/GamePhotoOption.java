package com.yy.hiyo.game.base.bean;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class GamePhotoOption {

    @SerializedName("savePhotoOption")
    @NotNull
    private SaveOption savePhotoOption;

    public final class SaveOption {

        @SerializedName("photoSavePath")
        @NotNull
        private String photoSavePath;
        final /* synthetic */ GamePhotoOption this$0;

        public SaveOption(GamePhotoOption r1) {
            this.this$0 = r1;
            this.photoSavePath = "";
        }

        @NotNull
        public final String getPhotoSavePath() {
            return this.photoSavePath;
        }

        public final void setPhotoSavePath(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.photoSavePath = r2;
        }
    }

    public GamePhotoOption() {
        this.savePhotoOption = new SaveOption(this);
    }

    @NotNull
    public final SaveOption getSavePhotoOption() {
        return this.savePhotoOption;
    }

    public final void setSavePhotoOption(@NotNull SaveOption r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.savePhotoOption = r2;
    }
}
