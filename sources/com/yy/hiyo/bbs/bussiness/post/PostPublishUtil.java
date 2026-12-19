package com.yy.hiyo.bbs.bussiness.post;

import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.DontProguardClass;
import com.yy.base.utils.d1;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
@DontProguardClass
public class PostPublishUtil {

    @DontProguardClass
    public static class PhotoStickerInfo implements Comparable<PhotoStickerInfo> {
        public int maskId;
        public String path;
        public long timestamp;

        public PhotoStickerInfo() {
        }

        /* JADX INFO: renamed from: compareTo, reason: avoid collision after fix types in other method */
        public int compareTo2(PhotoStickerInfo r5) {
            return Long.compare(this.timestamp, r5.timestamp);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(PhotoStickerInfo r1) {
            return compareTo2(r1);
        }

        public boolean equals(Object r3) {
            if (this != r3) goto L5;
            return true;
        L5:
            if (r3 != null) goto L7;
            return false;
        L7:
            if (getClass() == r3.getClass()) goto L10;
            return false;
        L10:
            return this.path.equals(((PhotoStickerInfo) r3).path);
        }

        public int hashCode() {
            return this.path.hashCode();
        }

        public String toString() {
            return "PhotoStickerInfo{path='" + this.path + "', maskId=" + this.maskId + ", timestamp=" + this.timestamp + '}';
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.utils.filestorage.b.l().D(true, "", "bbs_use_sticker_photo_id_" + com.yy.appbase.account.b.n());
        }
    }

    class b implements Runnable {
        final /* synthetic */ List a;

        b(List r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.yy.base.utils.filestorage.b.l().D(true, com.yy.base.utils.json.a.o(this.a), "bbs_use_sticker_photo_id_" + com.yy.appbase.account.b.n());
        }
    }

    class c implements Runnable {
        final /* synthetic */ String a;

        class a implements Runnable {
            final /* synthetic */ List a;
            final /* synthetic */ c b;

            a(c r1, List r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.base.utils.filestorage.b.l().D(true, com.yy.base.utils.json.a.o(this.a), "bbs_use_sticker_photo_id_" + com.yy.appbase.account.b.n());
            }
        }

        c(String r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = com.yy.base.utils.filestorage.b.l().t(true, "bbs_use_sticker_photo_id_" + com.yy.appbase.account.b.n());
            m.l("PostPublishUtil", "delete current photoValues: " + r0, new Object[0]);
            List r1 = com.yy.base.utils.json.a.i(r0, PhotoStickerInfo.class);     // Catch: Exception -> L14
            if (r.f(r1) == false) goto L6;
            return;
        L6:
            ArrayList r2 = new ArrayList(r1);     // Catch: Exception -> L14
            Iterator r3 = r2.iterator();     // Catch: Exception -> L14
        L8:
            if (r3.hasNext() == false) goto L12;
            PhotoStickerInfo r4 = (PhotoStickerInfo) r3.next();     // Catch: Exception -> L14
            if (r4.path.equals(this.a) == false) goto L8;
            r3.remove();     // Catch: Exception -> L14
            m.l("PostPublishUtil", "delete photo : " + r4.toString(), new Object[0]);     // Catch: Exception -> L14
            goto L8
        L12:
            u.q(new a(this, r2));     // Catch: Exception -> L14
            return;
        L14:
            e = move-exception;
            m.d("PostPublishUtil", "delete photo sticker info error: " + e.toString(), new Object[0]);
        }
    }

    public PostPublishUtil() {
    }

    public static void clearUseStickerId() {
        m.l("PostPublishUtil", "clear", new Object[0]);
        d1.w("bbs_use_sticker_video_id_" + com.yy.appbase.account.b.n(), -1);
        u.q(new a());
    }

    public static void deleteUsePhotoStickerId(String r3) {
        m.l("PostPublishUtil", "delete photo path: " + r3, new Object[0]);
        u.q(new c(r3));
    }

    public static int getUseStickerId() {
        int r0 = d1.l("bbs_use_sticker_video_id_" + com.yy.appbase.account.b.n(), -1);
        m.l("PostPublishUtil", "get video : " + r0, new Object[0]);
        if (r0 == (-1)) goto L5;
        return r0;
    L5:
        String r1 = com.yy.base.utils.filestorage.b.l().t(true, "bbs_use_sticker_photo_id_" + com.yy.appbase.account.b.n());
        m.l("PostPublishUtil", "get current photoValues: " + r1, new Object[0]);
        ArrayList r2 = new ArrayList(com.yy.base.utils.json.a.i(r1, PhotoStickerInfo.class));     // Catch: Exception -> L11
        if (r.f(r2) == false) goto L9;
        return -1;
    L9:
        Collections.sort(r2);     // Catch: Exception -> L11
        PhotoStickerInfo r3 = (PhotoStickerInfo) r2.get(0);     // Catch: Exception -> L11
        m.l("PostPublishUtil", "get photo :" + r3.toString(), new Object[0]);     // Catch: Exception -> L11
        return r3.maskId;
    L11:
        e = move-exception;
        m.d("PostPublishUtil", "save photo sticker info error: " + e.toString(), new Object[0]);
        return -1;
    }

    public static void saveUsePhotoStickerId(int r7, String r8) {
        m.l("PostPublishUtil", "save: " + r7 + ", path: " + r8, new Object[0]);
        if (r7 != (-1)) goto L5;
        return;
    L5:
        String r0 = com.yy.base.utils.filestorage.b.l().t(true, "bbs_use_sticker_photo_id_" + com.yy.appbase.account.b.n());
        m.l("PostPublishUtil", "save current photoValue: " + r0, new Object[0]);
        ArrayList r2 = new ArrayList(com.yy.base.utils.json.a.i(r0, PhotoStickerInfo.class));     // Catch: Exception -> L8
        PhotoStickerInfo r1 = new PhotoStickerInfo();     // Catch: Exception -> L8
        r1.path = r8;     // Catch: Exception -> L8
        r1.maskId = r7;     // Catch: Exception -> L8
        r1.timestamp = System.currentTimeMillis();     // Catch: Exception -> L8
        r2.add(r1);     // Catch: Exception -> L8
        u.q(new b(r2));     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        m.d("PostPublishUtil", "save photo sticker info error: " + e.toString(), new Object[0]);
    }

    public static void saveUseVideoStickerId(int r3) {
        m.l("PostPublishUtil", "save: " + r3, new Object[0]);
        d1.w("bbs_use_sticker_video_id_" + com.yy.appbase.account.b.n(), r3);
    }
}
