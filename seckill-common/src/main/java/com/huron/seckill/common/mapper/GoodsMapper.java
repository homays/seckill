package com.huron.seckill.common.mapper;

import com.huron.seckill.common.domain.Goods;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
 * <p>
 * 商品表 Mapper 接口
 * </p>
 *
 * @author huron
 * @since 2026-05-12
 */
@Mapper
public interface GoodsMapper extends BaseMapper<Goods> {

}
