import request from '@/utils/request'

// 查询挂号信息列表
export function listRegistered(query) {
  return request({
    url: '/registered/registered/list',
    method: 'get',
    params: query
  })
}

// 查询挂号信息详细
export function getRegistered(id) {
  return request({
    url: '/registered/registered/' + id,
    method: 'get'
  })
}

// 新增挂号信息
export function addRegistered(data) {
  return request({
    url: '/registered/registered',
    method: 'post',
    data: data
  })
}

// 修改挂号信息
export function updateRegistered(data) {
  return request({
    url: '/registered/registered',
    method: 'put',
    data: data
  })
}

// 删除挂号信息
export function delRegistered(id) {
  return request({
    url: '/registered/registered/' + id,
    method: 'delete'
  })
}
