package com.thunder.livesdk;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class LiveTranscoding {
    private String mAudioUrl;
    private int mBackgroundColor;
    private TranscodingImage mBackgroundImage;
    private ArrayList<TranscodingImage> mImageList;
    private String mLyricUrl;
    private MediaStreamLayout mMediaStreamLayout;
    private String mMediaUrl;
    private ArrayList<TranscodingText> mTextList;
    private TranscodingTimestamp mTimestamp;
    private int mTransCodingMode;
    private CustomTranscodingOptions mTranscodingModeOptions;
    private ArrayList<TranscodingUser> mUserList;

    public static class MediaStreamLayout {
        public float alpha;
        public boolean bCrop;
        public int cropH;
        public int cropW;
        public int cropX;
        public int cropY;
        public int layoutH;
        public int layoutW;
        public int layoutX;
        public int layoutY;
        public int zOrder;

        public MediaStreamLayout() {
            this.bCrop = true;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof MediaStreamLayout) == true) goto L5;
            return false;
        L5:
            MediaStreamLayout r5 = (MediaStreamLayout) r4;
            if (this.layoutX == r5.layoutX) goto L8;
        L11:
            return false;
        L8:
            if (this.layoutY != r5.layoutY) goto L11;
            return true;
        }

        public int hashCode() {
            return String.valueOf(((this.layoutX + this.layoutY) + this.layoutW) + this.layoutH).hashCode();
        }
    }

    public static class TranscodingUser {
        public float alpha;
        public int audioRoom;
        public boolean bCrop;
        public boolean bStandard;
        public int cropH;
        public int cropW;
        public int cropX;
        public int cropY;
        public int layoutH;
        public int layoutW;
        public int layoutX;
        public int layoutY;
        public String roomId;
        public String uid;
        public int zOrder;

        public TranscodingUser() {
            this.uid = "";
            this.roomId = "";
            this.alpha = 1.0f;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof TranscodingUser) == true) goto L5;
            return false;
        L5:
            TranscodingUser r5 = (TranscodingUser) r4;
            if (this.uid.equals(r5.uid) == true) goto L8;
        L11:
            return false;
        L8:
            if (this.roomId.equals(r5.roomId) == false) goto L11;
            return true;
        }

        public int hashCode() {
            return (this.uid + this.roomId).hashCode();
        }

        public String toString() {
            return "{TranscodingUser: uid " + this.uid + ", roomId " + this.roomId + ", bStandard " + this.bStandard + ", x " + this.layoutX + ", y " + this.layoutY + ", w " + this.layoutW + ", h " + this.layoutH + ", zOrder " + this.zOrder + ", bCrop " + this.bCrop + ", cropX " + this.cropX + ", cropY " + this.cropY + ", cropW " + this.cropW + ", cropH " + this.cropH + ", alpha " + this.alpha + ", audioRoom " + this.audioRoom + "}";
        }
    }

    public LiveTranscoding() {
        this.mAudioUrl = "";
        this.mLyricUrl = "";
        this.mMediaUrl = "";
        this.mUserList = new ArrayList();
        this.mTextList = new ArrayList();
        this.mImageList = new ArrayList();
        this.mBackgroundColor = 0;
    }

    public void addImages(ArrayList<TranscodingImage> r4) {
        this.mImageList.clear();
        if (r4.size() <= 4) goto L5;
        ArrayList<TranscodingImage> r0 = this.mImageList;
        ArrayList<TranscodingImage> r5 = r4.subList(0, 3);
    L6:
        r0.addAll(r5);
        return;
    L5:
        r0 = this.mImageList;
        r5 = r4;
        goto L6
    }

    public void addTexts(ArrayList<TranscodingText> r4) {
        this.mTextList.clear();
        if (r4.size() <= 3) goto L5;
        ArrayList<TranscodingText> r0 = this.mTextList;
        ArrayList<TranscodingText> r5 = r4.subList(0, 2);
    L6:
        r0.addAll(r5);
        return;
    L5:
        r0 = this.mTextList;
        r5 = r4;
        goto L6
    }

    public int addUser(TranscodingUser r2) {
        ArrayList<TranscodingUser> r0 = this.mUserList;
        if (r0 == null) goto L7;
        r0.add(r2);
        return 0;
    L7:
        return 0;
    }

    public String getAudioUrl() {
        return this.mAudioUrl;
    }

    public int getBackgroundColor() {
        return this.mBackgroundColor;
    }

    public TranscodingImage getBackgroundImage() {
        return this.mBackgroundImage;
    }

    public CustomTranscodingOptions getCustomTranscodingOptions() {
        return this.mTranscodingModeOptions;
    }

    public int getImageCount() {
        return this.mImageList.size();
    }

    public final ArrayList<TranscodingImage> getImages() {
        return this.mImageList;
    }

    public String getLyricUrl() {
        return this.mLyricUrl;
    }

    public MediaStreamLayout getMediaStreamLayout() {
        return this.mMediaStreamLayout;
    }

    public String getMediaUrl() {
        return this.mMediaUrl;
    }

    public int getTextCount() {
        return this.mTextList.size();
    }

    public final ArrayList<TranscodingText> getTexts() {
        return this.mTextList;
    }

    public TranscodingTimestamp getTimestamp() {
        return this.mTimestamp;
    }

    public int getTransCodingMode() {
        return this.mTransCodingMode;
    }

    public int getUserCount() {
        ArrayList<TranscodingUser> r0 = this.mUserList;
        if (r0 != null) goto L5;
        return 0;
    L5:
        if (r0.isEmpty() == false) goto L8;
        return 0;
    L8:
        return this.mUserList.size();
    }

    public final ArrayList<TranscodingUser> getUsers() {
        return this.mUserList;
    }

    public int removeAllUser() {
        this.mUserList.clear();
        return 0;
    }

    public int removeUser(String r3) {
        Iterator<TranscodingUser> r0 = this.mUserList.iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        if (r3.equals(r0.next().uid) == false) goto L4;
        r0.remove();
        goto L4
    L8:
        return 0;
    }

    public final int setAudioOnlyStandardSreamUrl(String r1, String r2) {
        this.mAudioUrl = r1;
        this.mLyricUrl = r2;
        this.mMediaUrl = "";
        this.mMediaStreamLayout = null;
        return 0;
    }

    public void setBackgroundColor(int r1) {
        this.mBackgroundColor = r1;
    }

    public void setBackgroundImage(TranscodingImage r1) {
        this.mBackgroundImage = r1;
    }

    public void setCustomTranscodingOptions(CustomTranscodingOptions r1) {
        this.mTranscodingModeOptions = r1;
    }

    public final int setMediaStandardSream(String r1, MediaStreamLayout r2) {
        this.mMediaUrl = r1;
        this.mMediaStreamLayout = r2;
        this.mAudioUrl = "";
        this.mLyricUrl = "";
        return 0;
    }

    public void setTimestamp(TranscodingTimestamp r1) {
        this.mTimestamp = r1;
    }

    public void setTransCodingMode(int r1) {
        this.mTransCodingMode = r1;
    }

    public void setUsers(ArrayList<TranscodingUser> r2) {
        this.mUserList.clear();
        if (r2 == null) goto L6;
        this.mUserList.addAll(r2);
        return;
    }
}
