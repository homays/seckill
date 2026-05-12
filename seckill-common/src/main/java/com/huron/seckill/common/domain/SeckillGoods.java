package com.huron.seckill.common.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * <p>
 * 秒杀商品关联表
 * </p>
 *
 * @author huron
 * @since 2026-05-12
 */
@Getter
@Setter
@TableName("t_seckill_goods")
public class SeckillGoods implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 活动ID
     */
    @TableField("activity_id")
    private Long activityId;

    /**
     * 商品ID
     */
    @TableField("goods_id")
    private Long goodsId;

    /**
     * 秒杀展示名称(简短，用于列表)
     */
    @TableField("seckill_title")
    private String seckillTitle;

    /**
     * 秒杀展示图片(用于列表)
     */
    @TableField("seckill_img")
    private String seckillImg;

    /**
     * 秒杀价
     */
    @TableField("seckill_price")
    private BigDecimal seckillPrice;

    /**
     * 秒杀库存总量(不变)
     */
    @TableField("seckill_total")
    private Integer seckillTotal;

    /**
     * 秒杀剩余库存(扣减)
     */
    @TableField("seckill_stock")
    private Integer seckillStock;

    /**
     * 秒杀限购数量
     */
    @TableField("seckill_limit")
    private Integer seckillLimit;

    /**
     * 展示排序(数字越小越靠前)
     */
    @TableField("sort")
    private Integer sort;

    /**
     * 版本号(乐观锁)
     */
    @TableField("version")
    private Integer version;

    /**
     * 是否删除(0:未删除 1:已删除)
     */
    @TableField("is_deleted")
    private Byte isDeleted;

    /**
     * 创建时间
     */
    @TableField("create_time")
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @TableField("update_time")
    private LocalDateTime updateTime;
}
